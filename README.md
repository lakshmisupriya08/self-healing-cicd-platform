# Self-Healing Application Deployment Platform
## Project Overview

The Self-Healing Application Deployment Platform is a DevOps project that automates application build, testing, security scanning, containerization, and deployment using CI/CD and Kubernetes.
It uses Kubernetes self-healing capabilities to recover failed application pods and Helm rollback to restore previous releases when deployments fail. Prometheus and Grafana are used for monitoring and alerting.

## Technologies Used

- **Programming Language:** Java
- **Build Tool:** Maven
- **Version Control:** Git and GitHub
- **CI/CD:** GitHub Actions
- **Containerization:** Docker
- **Security Scanning:** Trivy
- **Container Orchestration:** Kubernetes
- **Deployment Management:** Helm
- **Monitoring:** Prometheus and Grafana

## Project Workflow

1. Developers push application code to GitHub.
2. GitHub Actions automatically builds and tests the application.
3. Trivy scans the application image for security vulnerabilities.
4. Docker builds and publishes the application image.
5. Helm deploys the application to Kubernetes.
6. Kubernetes automatically recovers failed application pods.
7. Helm rolls back to the previous release if a deployment fails.
8. Prometheus and Grafana monitor the application and provide alerts.

## Architecture Diagram

```mermaid
flowchart TD
    A[Developer] --> B[GitHub Repository]
    B --> C[GitHub Actions]
    C --> D[Build and Tests]
    D --> E[Trivy Code and Dependency Scan]
    E --> F[Docker Image Build]
    F --> G[Trivy Image Scan]
    G --> H[Image Registry]
    H --> I[Helm Deployment]

    I -->|Failure| J[Helm Automatic Rollback]
    J --> K[Restore Previous Release]

    I -->|Success| L[Kubernetes Cluster]
    L --> M[Deployment - 2 Replicas]
    M --> N[Self-Healing Pods]
    M --> O[Kubernetes Service]
    O --> P[Ingress - External Access]
    P --> Q[End Users]

    L --> R[Prometheus]
    R --> S[Grafana Dashboard and Alerts]
```
## Prerequisites

- Java 17
- Maven
- Git
- Docker
- Kubernetes
- Minikube
- Helm

## Setup Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/lakshmisupriya08/self-healing-cicd-platform.git
   cd self-healing-cicd-platform
   ```

2. Build the application:

   ```bash
   mvn clean package
   ```

3. Build the Docker image:

   ```bash
   docker build -t self-healing-app:v5 .
   ```

4. Start Minikube:

   ```bash
   minikube start
   ```

5. Deploy the application using Helm:

   ```bash
   helm upgrade --install self-healing-app ./self-healing-app
   ```

6. Check the application health:

   Start port forwarding:

   ```bash
   kubectl port-forward deployment/self-healing-app 8080:8080
   ```

   Open the following URL in your browser:

   `http://localhost:8080/actuator/health`

   Expected response:

   ```json
   {
     "status": "UP"
   }
   ```

## Monitoring and Alerting

Prometheus collects application and Kubernetes metrics, while Grafana provides dashboards and alerting.

The project includes:
- Application monitoring.
- Kubernetes pod monitoring.
- Pod restart alerts.
- Pod readiness alerts.
- Gmail notifications for alerts.

## Project Structure

```text
self-healing-cicd-platform/
|-- .github/
|   |-- workflows/
|-- k8s/
|-- monitoring/
|-- self-healing-app/
|   |-- templates/
|   |-- Chart.yaml
|   |-- values.yaml
|-- src/
|   |-- main/
|   |-- test/
|-- Dockerfile
|-- pom.xml
|-- .gitignore
|-- README.md
```

## Screenshots

### GitHub Actions CI/CD Pipeline
![GitHub Actions Pipeline](docs/screenshots/pipeline.png)

### Kubernetes Deployment
![Kubernetes Pods](docs/screenshots/pods.png)

### Prometheus and Grafana Monitoring
![Grafana Dashboard](docs/screenshots/grafana.png)

### Gmail Alert Notifications

**Alert Firing:**
![Gmail Alert Firing](docs/screenshots/gmail-alert-firing.png)

**Alert Resolved:**
![Gmail Alert Resolved](docs/screenshots/gmail-alert-resolved.png)

## Application Health Check

The application exposes a health endpoint to verify its status.

**Endpoint:**

```text
http://localhost:8080/actuator/health
```

**Expected Response:**

```json
{
  "status": "UP",
  "application": "self-healing-cicd-platform"
}
```