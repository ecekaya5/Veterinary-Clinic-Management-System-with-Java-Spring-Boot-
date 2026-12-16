# Veterinary Clinic Management System

This is a full-stack web application I built for my university coursework to manage daily veterinary clinic operations. It handles pet owners, pets, clinical appointments, and medical treatments using a layered REST API architecture.

## Tech Stack
* **Backend:** Java, Spring Boot, Spring Data JPA, Maven
* **Frontend:** React, Vite, HTML/CSS
* **Database:** MySQL
* **API Docs:** Swagger (OpenAPI)

## Database Relationships
The system is designed around four main entities with relational mappings:
* **Owner → Pet (`One-to-Many`):** An owner can register multiple pets.
* **Pet → Appointment (`One-to-Many`):** A pet can have multiple clinical appointments over time.
* **Appointment ↔ Treatment (`Many-to-Many`):** Multiple treatments can be assigned to a single appointment, and the same treatment can be used across different appointments via a join table (`appointment_treatments`).

## Main Features
* Add, list, and delete owners, pets, appointments, and treatments.
* Link new pets to existing owners and schedule appointments for specific pets.
* Assign multiple treatments to an appointment and view them directly in the appointments table.
* Interactive API testing via Swagger UI.

## How to Run Locally

### 1. Database Setup
Create a MySQL database named `vet_db` (or update the username/password in `backend/src/main/resources/application.properties`). Tables are generated automatically on startup (`ddl-auto=update`).

### 2. Backend (Spring Boot)
Open the `backend` folder in Eclipse or IntelliJ and run `VetprojectApplication.java`.
* API runs on: `http://localhost:8080`
* Swagger UI: `http://localhost:8080/swagger-ui/index.html`

### 3. Frontend (React)
Open a terminal inside the `frontend` folder and run:
```bash
npm install
npm run dev
