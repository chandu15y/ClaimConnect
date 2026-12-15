# ClaimConnect – Insurance Claim Processing System

## Project Overview

ClaimConnect is a full-stack, microservices-based Insurance Claim Processing System developed using **Java Spring Boot and React.js**. The application streamlines the end-to-end insurance claim lifecycle by connecting hospitals, patients, and insurance companies through role-based workflows.

The system follows a microservices architecture to ensure scalability, modularity, maintainability, and secure communication between services.

## Architecture

The application follows a distributed microservices architecture consisting of an API Gateway, Eureka Discovery Server, Config Server, and four business microservices.

### Architecture Components

- **API Gateway:** Spring Cloud Gateway handles incoming client requests, API routing, and centralized security.
- **Eureka Server:** Provides dynamic service discovery and service registration.
- **Config Server:** Manages centralized configurations for all microservices using a GitHub-based configuration repository.
- **Microservices:** Four independent services handle different business functionalities.
- **React Frontend:** Provides role-specific user interfaces for hospitals, patients, and insurance companies.

## Microservices & Functionalities

### 1. Hospital Service
- Allows hospitals to log in to the application.
- Enables hospitals to initiate insurance claim requests on behalf of patients.
- Manages hospital-related claim processing and patient treatment details.

### 2. Patient Service
- Allows patients to view submitted claim requests.
- Enables patients to Accept, Reject, or Revert claim requests.
- Manages patient information and claim-related interactions.

### 3. Insurance Company Service
- Enables insurance officers to review claim requests after patient approval.
- Allows insurance companies to approve valid claims.
- Handles insurance policy verification and claim settlement operations.

### 4. Claim Request Service
- Acts as the central orchestrator of the claim processing lifecycle.
- Coordinates claim submissions and processing workflows.
- Manages interactions between hospital, patient, and insurance company services.

## Key Features

- Microservices-based architecture for scalability and modularity.
- Secure API Gateway for centralized request routing.
- Dynamic service discovery using Netflix Eureka.
- Centralized configuration management using Spring Cloud Config Server.
- Inter-service communication using OpenFeign clients.
- JWT-based authentication and authorization.
- Role-Based Access Control (RBAC) for hospitals, patients, and insurance providers.
- RESTful API integration between frontend and backend services.
- Interactive and role-specific frontend using React and Redux.
- Persistent data management using MySQL.
- Docker-based containerization with Kubernetes deployment support.

## Technology Stack

Category                        Technologies 
Backend                         Java, Spring Boot 
Microservices                   Spring Cloud 
API Gateway                     Spring Cloud Gateway 
Service Discovery               Netflix Eureka 
Configuration                   Spring Cloud Config Server 
Inter-Service Communication     OpenFeign, REST APIs 
Security                        Spring Security, JWT 
Frontend                        React.js, Redux, Axios 
UI Framework                    Bootstrap CSS 
Database                        MySQL 
Containerization                Docker 
Orchestration                   Kubernetes 
Version Control                 Git, GitHub 

## Application Workflow

1. Users access the application through the React frontend.
2. Requests are routed through the Spring Cloud API Gateway.
3. Eureka Server helps identify and locate the required microservice.
4. Hospitals initiate claim requests on behalf of patients.
5. Patients review the submitted claims and Accept, Reject, or Revert them.
6. Insurance officers process claims after patient approval.
7. The Claim Request Service coordinates the overall claim lifecycle.
8. MySQL maintains persistent application data.

## Security

- JWT-based authentication for secure user access.
- Spring Security for endpoint protection.
- Role-Based Access Control (RBAC) to restrict functionalities based on user roles.
- Centralized API routing through Spring Cloud Gateway.

## Repository Structure

```text
ClaimConnect/
│
├── Backend/
│   ├── APIGateway/
│   ├── EurekaServer/
│   ├── ConfigServer/
│   ├── HospitalService/
│   ├── PatientService/
│   ├── InsuranceCompanyService/
│   └── ClaimRequestService/
│
└── Frontend/
    ├── public/
    ├── src/
    └── package.json

