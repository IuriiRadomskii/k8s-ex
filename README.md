# K8s-ex — Kubernetes Learning Project

## Overview

This is an educational project focused on learning Kubernetes cluster operations, `kubectl` utility usage, and deploying a Quarkus application running on GraalVM native image.

## Goals

- Learn how to work with a Kubernetes cluster
- Master the `kubectl` command-line tool
- Deploy a Quarkus application as a GraalVM native executable
- Understand networking and pod communication within a Kubernetes cluster

## Setup

- **Host OS:** Windows 11
- **Kubernetes Environment:** WSL (Ubuntu)
- **Runtime:** GraalVM Native Image
- **Framework:** Quarkus

## Application Description

The project contains a simple application with two REST controllers:

1. **TestResource** — Returns a "Hello World" response along with some request metadata and current JVM information.
2. **NginxResource** — Forwards requests to an Nginx service deployed in the same Kubernetes cluster.

## Kubernetes Resources

The following Kubernetes manifests are included:

- `deployment.yaml` — Deployment configuration for the Quarkus application
- `service.yaml` — Service definition for exposing the application
- `configs.yaml` — ConfigMap for application configuration

## Results & Learnings

- Created Kubernetes manifests: Deployment, Service, and ConfigMap
- Gained practical experience with `kubectl` for starting, stopping, rolling out pods, and cluster administration
- Developed understanding of pod networking and inter-service communication within a Kubernetes cluster

---

## Build & Deployment Commands

### Windows 11 PowerShell

#### Set Gradle Alias

```shell
Set-Alias -Name gradle -Value ./gradlew
```

#### Build Native Image

```shell
gradle build "-Dquarkus.native.enabled=true" "-Dquarkus.native.container-build=true" "-Dquarkus.package.jar.enabled=false"
```

#### Build Docker Image

```shell
docker build -f src/main/docker/Dockerfile.native-micro -t iuriiradomskii/k8s-ex:2.0.3 -t iuriiradomskii/k8s-ex:latest .
```

#### Tag Image as Latest

```shell
docker tag iuriiradomskii/k8s-ex:2.0.3 iuriiradomskii/k8s-ex:latest
```

#### Push Image to Docker Hub

```shell
docker push iuriiradomskii/k8s-ex
```

---

### WSL (Ubuntu) — Kubernetes Deployment

#### Apply Kubernetes Manifests

```shell
kubectl apply -f configs.yaml -f service.yaml -f deployment.yaml
```

#### Restart Deployment (Rolling Update)

```shell
kubectl rollout restart deployment q-ex-app
```

---

## Project Structure

```
k8s-ex/
├── src/
│   └── main/
│       ├── docker/              # Dockerfiles
│       ├── kotlin/              # Application source code
│       │   └── org.radomskii.resources/
│       │       ├── NginxResource   # Nginx forwarding controller
│       │       └── TestResource    # Hello World controller
│       ├── kubernetes/          # K8s manifests
│       │   ├── configs.yaml
│       │   ├── deployment.yaml
│       │   └── service.yaml
│       └── resources/
│           └── application.properties
├── build.gradle.kts
└── README.md
```

## License

This project is for educational purposes only.
```