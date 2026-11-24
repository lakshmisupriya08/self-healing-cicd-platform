package com.example.selfhealing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnHealthStatus() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.application").value("self-healing-cicd-platform"));
    }
    @Test
    void shouldReturnApplicationInfo() throws Exception {
        mockMvc.perform(get("/info"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.application").value("self-healing-cicd-platform"))
               .andExpect(jsonPath("$.version").value("1.0.0"));
    }
    @Test
    void shouldReturnHomeResponse() throws Exception {
        mockMvc.perform(get("/"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.message").value("Welcome to Self-Healing CI/CD Platform"))
               .andExpect(jsonPath("$.status").value("Running"))
               .andExpect(jsonPath("$.version").value("1.0.0"));
    }
}
