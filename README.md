# Smart City Management System

An enterprise-style smart city management platform with modules for citizen complaints, smart parking, waste collection & IoT bin telemetry, traffic signal monitoring, emergency SOS dispatch, and street lighting grid control — built as a microservice-oriented Java backend with a React frontend.

## Features

- **Complaints Portal** — citizens submit complaints; department managers assign field workers and track resolution status
- **Smart Parking & QR** — real-time spot availability, QR-based parking reservations
- **Waste Collection & IoT Telemetry** — live bin fill-level monitoring, critical/near-full alerts, worker assignment, and collection dispatch
- **Traffic Signals** — intersection signal status and congestion level tracking
- **Emergency SOS** — trigger and track emergency alerts with responder unit dispatch
- **Street Lighting** — grid-level lighting control (ON / OFF / AUTOMATIC) and energy consumption telemetry
- **Audit Trail & Logs** — system-wide action logging for accountability
- **Role-based views** — Citizen, Field Worker, Department Manager, and City Admin dashboards

## Tech Stack

- **Backend:** Java, Spring Boot (microservices: `citizen-service`, `complaint-service`, `emergency-service`, `waste-service`, and `backend-core`)
- **Frontend:** React (Vite)
- **Database:** SQL (see `database/schema.sql`)
- **Containerization:** Docker

## Project Structure

smart-city-management-system/
├── backend-core/ # Core backend module
├── citizen-service/ # Citizen-facing service
├── complaint-service/ # Complaints microservice
├── emergency-service/ # Emergency SOS microservice
├── waste-service/ # Waste collection microservice
├── database/ # SQL schema
├── docker/ # Docker configs
└── frontend-web/ # React + Vite frontend
└── src/
├── pages/ # Dashboard, Waste, Parking, Traffic, Emergency, Street Lights, Complaints, Audit Logs
└── services/api.js # API client (hybrid live/mock fallback)


## Getting Started (Frontend)

```bash
cd frontend-web
npm install
npm run dev
```

The app runs at `http://localhost:3000` by default. If no backend is running, the frontend automatically falls back to realistic in-memory mock data so the UI is fully functional for demos and development.

## Getting Started (Backend)

Each Java microservice can be built and run independently via Maven:

```bash
cd <service-name>
mvn spring-boot:run
```

Refer to each service's own `README.md` for endpoint details.

## Roles

The app supports switching between four roles from the top navigation bar:
- **Citizen** — submit complaints, reserve parking
- **Field Worker** — view and act on assigned tasks
- **Dept Manager** — assign workers, manage department-level operations
- **City Admin** — full access, including adding new bin locations and streetlight zones

## Final look
<img width="1440" height="812" alt="Screenshot 2026-07-23 at 12 03 12 PM" src="https://github.com/user-attachments/assets/525848cc-cd1e-4fee-98db-717b7a5a9a86" />
<img width="1439" height="784" alt="Screenshot 2026-07-23 at 12 04 19 PM" src="https://github.com/user-attachments/assets/12da73e2-6858-4ffb-b407-e8c7bed4fef6" />
<img width="1440" height="721" alt="Screenshot 2026-07-23 at 12 04 57 PM" src="https://github.com/user-attachments/assets/7aeb82ce-c9ab-40b4-a8a4-0b0cf9ebe259" />
<img width="1439" height="817" alt="Screenshot 2026-07-23 at 12 04 34 PM" src="https://github.com/user-attachments/assets/2e5b9f86-b1ab-473e-a71c-88dd3ba3eebb" />
<img width="1433" height="637" alt="Screenshot 2026-07-23 at 12 05 03 PM" src="https://github.com/user-attachments/assets/7cbf233d-b86c-4e2f-95fa-6b674562b633" />
<img width="1440" height="714" alt="Screenshot 2026-07-23 at 12 05 12 PM" src="https://github.com/user-attachments/assets/fd431b7a-edb4-48fa-9827-a4d13203e8cc" />
<img width="1440" height="686" alt="Screenshot 2026-07-23 at 12 05 19 PM" src="https://github.com/user-attachments/assets/da7c9a92-83cf-47c8-a6c9-8ef55d15187d" />
<img width="1440" height="804" alt="Screenshot 2026-07-23 at 12 05 40 PM" src="https://github.com/user-attachments/assets/738738e4-b959-4b93-ad8d-37b5131df2c2" />
<img width="1440" height="742" alt="Screenshot 2026-07-23 at 12 05 47 PM" src="https://github.com/user-attachments/assets/1c2414c6-1e7b-4465-91dd-d6101d035636" />
<img width="1440" height="750" alt="Screenshot 2026-07-23 at 12 06 19 PM" src="https://github.com/user-attachments/assets/1652b069-e5ad-4b1d-ab0e-ab4e07f27ee3" />
