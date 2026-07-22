# 🏙️ Enterprise Smart City Management Platform

[![Java 21](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Security-JWT%20%2B%20RBAC-blue.svg)](https://spring.io/projects/spring-security)
[![React](https://img.shields.io/badge/React-18-blue.svg)](https://react.dev/)
[![Docker](https://img.shields.io/badge/Docker-Containers-blue.svg)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

An enterprise-grade, full-stack **Smart City Management Platform** engineered with a service-oriented modular architecture. Designed to manage municipal infrastructure domains—including citizen complaints, smart parking with QR ticketing, IoT waste telemetry, traffic signal phases, emergency SOS dispatch, and street lighting grids.

---

## 📐 Repository & Service Architecture

Structured as a **Modular Monolith ready for Microservices Migration**, where each domain is isolated into clear service contracts and package boundaries:

```
smart-city-management-system/
├── auth-service/                # Auth & RBAC Microservice Specs
├── citizen-service/             # Citizen Profile Service Specs
├── complaint-service/           # Complaint Lifecycle & Ticketing Specs
├── parking-service/             # Parking Lot & QR Pass Specs
├── traffic-service/             # Traffic Signal & Incident Specs
├── waste-service/               # Waste Bin IoT Telemetry Specs
├── emergency-service/           # Emergency SOS & Dispatch Specs
├── notification-service/        # Alert Dispatcher Specs
├── analytics-service/           # City Executive Metrics Specs
│
├── backend-core/                # Spring Boot 3 Java 21 Unified Execution Core
│   ├── src/main/java/com/smartcity/
│   │   ├── config/              # Security, JWT, OpenAPI, Audit Aspect Config
│   │   ├── domain/              # JPA Entities (User, Complaint, Parking, Waste, SOS, etc.)
│   │   ├── repository/          # Spring Data JPA Repositories
│   │   ├── dto/                 # Request/Response Data Transfer Objects
│   │   ├── service/             # Business Logic & Workflow Engine
│   │   ├── controller/          # REST API Controllers (@RestController)
│   │   └── exception/           # Global RFC 7807 Problem Details Handler
│   └── src/main/resources/      # application.yml & H2/Postgres profiles
│
├── frontend-web/                # Modern React + Vite Dynamic Web Application
│   ├── src/
│   │   ├── components/          # Reusable UI Glassmorphism components
│   │   ├── pages/               # Domain views (Dashboard, Complaints, Parking, Waste, etc.)
│   │   ├── services/            # Hybrid API Client & Fallback Adapter
│   │   └── index.css            # Curated Design System & Utility Tokens
│
├── database/                    # SQL DDL Schema Migration & Seed Scripts
├── docker/                      # Multi-container Dockerfile & docker-compose.yml
└── docs/                        # Architecture & API Specification Docs
```

---

## ⚡ Technology Stack

- **Backend**: Java 21 LTS, Spring Boot 3.2.3, Spring Security 6, JJWT, Spring Data JPA, H2 Database (In-Memory Dev), PostgreSQL (Prod/Docker), Maven.
- **Frontend**: React 18, Vite, Modern Vanilla CSS Design System with Glassmorphism, Responsive Grid, and Dark Theme.
- **DevOps & Docs**: Docker, Docker Compose, OpenAPI 3.0 (Swagger UI).

---

## 🚀 Key Modules & Enterprise Capabilities (Phases 1 - 8)

| Phase | Module | Key Features |
| :--- | :--- | :--- |
| **Phase 1** | **Auth & User Management** | JWT authentication, RBAC (`ROLE_CITIZEN`, `ROLE_WORKER`, `ROLE_DEPT_MANAGER`, `ROLE_ADMIN`), Audit trail logging, Global search. |
| **Phase 2** | **Citizen Complaints Portal** | Geolocation issue logging, department auto-routing, field worker task assignment, status progression (`SUBMITTED` -> `ASSIGNED` -> `IN_PROGRESS` -> `RESOLVED` -> `VERIFIED`). |
| **Phase 3** | **Smart Parking & QR Passes** | Real-time lot occupancy gauges, slot reservation, automatic fee calculation, digital QR code ticket generation. |
| **Phase 4** | **Smart Waste Management** | IoT bin fill telemetry simulation (0-100%), automated alert triggers (`OK`, `NEAR_FULL`, `CRITICAL`), truck routing recommendations. |
| **Phase 5** | **Traffic & Signal Control** | Intersection signal light phase toggles (`RED`, `YELLOW`, `GREEN`), congestion density tracking, active road incident counter. |
| **Phase 6** | **Emergency SOS Dispatch** | Instant emergency alert broadcast (Medical, Fire, Police, Hazard), high-priority dispatcher board, unit assignment. |
| **Phase 7** | **Smart Street Lighting** | Operational grid status (`ON`, `OFF`, `AUTOMATIC`, `FAULT`), energy load metrics (kWh), automated night schedules. |
| **Phase 8** | **City Command Center** | Aggregated executive KPIs, live SLA indicators, domain health metrics, system audit trail browser. |

---

## 🔑 Default User Credentials

| Role | Username | Password | Access Level |
| :--- | :--- | :--- | :--- |
| **City Admin** | `admin` | `admin123` | Full system governance, audit logs, global analytics |
| **Dept Manager** | `manager_sanitation` | `manager123` | Worker task assignment, status overrides |
| **Field Worker** | `worker_dave` | `worker123` | Work order progression (`Start Work`, `Mark Resolved`) |
| **Citizen** | `citizen_alice` | `citizen123` | Issue submission, parking reservations, SOS triggers |

---

## 🛠️ Quick Start Instructions

### Method 1: Running with Docker Compose (Recommended)

```bash
cd docker
docker-compose up --build
```
- **Backend API**: `http://localhost:8080/api/v1`
- **Swagger Documentation**: `http://localhost:8080/swagger-ui.html`
- **Frontend Dashboard**: `http://localhost:3000`

### Method 2: Running Backend & Frontend Locally

#### 1. Start Spring Boot Backend
```bash
cd backend-core
mvn spring-boot:run
```

#### 2. Start React Web Frontend
```bash
cd frontend-web
npm install
npm run dev
```

---

## 📖 API Documentation

Once the backend is running, access the interactive OpenAPI / Swagger specification at:
`http://localhost:8080/swagger-ui.html`
