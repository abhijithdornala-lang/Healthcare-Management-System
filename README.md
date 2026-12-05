# 🏥 Healthcare Management System (MedCare HMS)

A Java-based web and desktop application designed to simplify hospital administration by managing patient information, doctor details, appointments, and doctor schedules through a centralized platform.

The project demonstrates Java development, Spring Boot backend development, PostgreSQL database integration, REST API communication, frontend design, and desktop application integration using Electron.

---

## 📌 Table of Contents

1. Project Overview
2. Objectives
3. Features
4. Technology Stack
5. Project Architecture
6. Project Structure
7. Database Design
8. Prerequisites
9. Installation and Setup
10. Running the Application
11. API Testing
12. Testing and Verification
13. Deployment
14. Code Quality
15. Team Members and Collaboration
16. Future Enhancements
17. Conclusion

---

## 1. Project Overview

MedCare HMS is a centralized application developed to organize essential hospital management activities.

It provides modules for managing patients, doctors, appointments, and doctor schedules. The backend is developed using Java and Spring Boot, while PostgreSQL is used to store application data.

The application also includes an Electron-based desktop interface that connects to the deployed backend.

## 2. Objectives

- Organize and maintain patient information.
- Manage doctor details and availability.
- Schedule and manage patient appointments.
- Configure doctors' working days and shift timings.
- Provide a user-friendly web interface.
- Integrate the Java backend with a PostgreSQL database.
- Provide access through a desktop application.

## 3. Features

### 📊 Dashboard
- Provides an overview of hospital activities.
- Displays patient, doctor, and appointment information.
- Shows today's appointment schedule.

### 🧑‍⚕️ Patient Management
- Register new patients.
- View patient records.
- Maintain patient information.

### 👨‍⚕️ Doctor Management
- Add doctor information.
- View and manage doctor records.
- Maintain doctor availability information.

### 📅 Appointment Management
- Create patient appointments.
- View and filter appointments.
- Manage appointment status.
- Validate appointment scheduling against doctor availability.

### 🕒 Doctor Schedule Management
- Configure doctors' working days.
- Define shift start and end times.
- Manage doctor availability.
- Check scheduling conflicts.

### 🖥️ Desktop Application
- Provides a desktop interface using Electron.
- Connects to the deployed healthcare management application.

---

## 4. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| Frontend | HTML, CSS, JavaScript |
| Database | PostgreSQL |
| ORM / Database Access | Spring Data JPA, Hibernate |
| API Communication | REST APIs |
| Build Tool | Maven |
| Desktop Framework | Electron |
| Version Control | Git and GitHub |
| Backend Deployment | Render |

---

## 5. Project Architecture

The application follows a layered backend architecture to separate responsibilities and improve maintainability.

### Architecture Flow

```text
        User
         |
         v
   Frontend Interface
   HTML, CSS, JavaScript
         |
         v
      REST APIs
         |
         v
  Spring Boot Backend
         |
         v
     Controller
         |
         v
       Service
         |
         v
     Repository
         |
         v
   Spring Data JPA
         |
         v
     PostgreSQL
```

### Backend Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains application business logic |
| Repository | Performs database operations |
| Entity | Represents database tables |
| DTO | Transfers data between application layers |

This layered structure helps separate business logic, database operations, and request handling.

---

## 6. Project Structure

```text
Healthcare-Management-System/
│
├── backend/
│   ├── .mvn/
│   │   └── wrapper/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/healthcare/
│   │       │       ├── controller/
│   │       │       ├── service/
│   │       │       ├── repository/
│   │       │       ├── entity/
│   │       │       ├── dto/
│   │       │       └── exception/
│   │       │
│   │       └── resources/
│   │
│   ├── pom.xml
│   └── Dockerfile
│
├── database/
│   └── healthcare_management.sql
│
├── desktop/
│   ├── electron.js
│   ├── package.json
│   └── package-lock.json
│
├── frontend/
│   ├── index.html
│   ├── css/
│   └── js/
│
├── .gitignore
└── README.md
```

**Note:** This structure describes the main project directories and backend layers. Refer to the repository for the complete source files.

---

## 7. Database Design

The application uses **PostgreSQL** as its relational database.

### Main Database Tables

| Table | Description |
|---|---|
| patients | Stores patient information |
| doctors | Stores doctor information |
| doctor_schedules | Stores doctors' working days and shift timings |
| appointments | Stores patient appointment details |

### Database Relationships

- A patient can have multiple appointments.
- A doctor can have multiple appointments.
- A doctor can have multiple schedule entries.
- Each appointment is associated with a patient and a doctor.

### Database Schema

The SQL schema and initial database data are available at:

`database/healthcare_management.sql`

**Important:** The SQL script includes `DROP TABLE` statements. Use it only when creating a fresh or test database. Do not execute it against a production database containing important records.

---

## 8. Prerequisites

Install the following software before running the project locally:

| Software | Purpose |
|---|---|
| Java JDK 17 | Run the Spring Boot backend |
| PostgreSQL | Database management |
| Maven | Backend build and dependency management |
| Node.js and npm | Run the Electron desktop application |
| Git | Version control |
| VS Code / IntelliJ IDEA | Development environment |

---

## 9. Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/abhijithdornala-lang/Healthcare-Management-System.git
```

Navigate to the project directory:

```bash
cd Healthcare-Management-System
```

### Step 2: Create the PostgreSQL Database

Open PostgreSQL using pgAdmin or the PostgreSQL command line.

Create a database:

```sql
CREATE DATABASE healthcare_db;
```

### Step 3: Execute the Database Schema

After creating the database, execute the SQL script:

```bash
psql -U postgres -d healthcare_db -f database/healthcare_management.sql
```

Alternatively, open `healthcare_management.sql` in pgAdmin and execute it against the newly created database.

**Warning:** The script drops existing tables. Use a fresh or test database.

### Step 4: Configure Database Credentials

Configure the following environment variables for the backend:

```text
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/healthcare_db
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password
```

Replace the example values with your own PostgreSQL credentials.

Never upload actual database passwords or sensitive credentials to GitHub.

---

## 10. Running the Application

### A. Run the Spring Boot Backend

Open a terminal:

```bash
cd backend
```

Run the backend using Maven:

```bash
mvn spring-boot:run
```

Alternatively, build the application:

```bash
mvn package -DskipTests
```

Run the generated JAR from the backend directory:

```bash
java -jar target/healthcare-management-system-1.0.0.jar
```

### B. Access the Web Application

After starting the backend, open the application using the configured local application address and port.

For the deployed application, use:

https://healthcare-backend-mwjq.onrender.com/

### C. Run the Desktop Application

Open another terminal:

```bash
cd desktop
```

Install dependencies:

```bash
npm install
```

Start the Electron application:

```bash
npm start
```

The desktop application is configured to connect to the deployed backend.

### D. Build the Windows Installer

To generate a Windows installer, use:

```bash
npm run dist
```

---

## 11. API Testing

The application exposes REST APIs for communication between the frontend and backend.

### Example: Retrieve Appointments by Date

**HTTP Method:** GET

**Endpoint:**

```text
/api/appointments?date=2026-12-03
```

**Example deployed API:**

https://healthcare-backend-mwjq.onrender.com/api/appointments?date=2026-12-03

The endpoint returns appointment information in JSON format.

Example response structure:

```json
[
  {
    "id": 1,
    "patient": {
      "id": 1,
      "fullName": "Sample Patient"
    },
    "doctor": {
      "id": 1,
      "fullName": "Sample Doctor"
    },
    "appointmentDate": "2026-12-03",
    "startTime": "10:00:00",
    "endTime": "10:30:00",
    "status": "Scheduled"
  }
]
```

The example illustrates the response structure; actual records depend on the database.

---

## 12. Testing and Verification

The following application functions should be verified during testing:

| Test Area | Verification |
|---|---|
| Backend execution | Verify that the Spring Boot application starts successfully |
| Database connectivity | Verify PostgreSQL connection |
| Patient management | Test patient registration and record retrieval |
| Doctor management | Test doctor creation and retrieval |
| Doctor schedules | Verify working days, shifts and availability |
| Appointment management | Test appointment creation and filtering |
| REST API | Verify HTTP responses and JSON data |
| Desktop application | Verify Electron launches and connects to the application |
| User interface | Check navigation, forms and layout on different screen sizes |

Testing should be performed with valid and invalid inputs to check application behavior and error handling.

---

## 13. Deployment

The Spring Boot backend is deployed using Render.

**Live Application:**

https://healthcare-backend-mwjq.onrender.com/

**GitHub Repository:**

https://github.com/abhijithdornala-lang/Healthcare-Management-System

The deployed backend connects to the configured PostgreSQL database.

**Deployment Note:** The Render free instance may spin down after inactivity. The first request after inactivity can take longer to respond.

---

## 14. Code Quality

The project follows a modular backend structure.

- Separate controller, service and repository layers.
- Reusable methods for application operations.
- Entity classes for database representation.
- DTOs for transferring application data.
- Exception handling for application errors.
- Maven for dependency management and building.
- Git and GitHub for version control.

---

## 15. Team Members and Collaboration

**University:** Galgotias University  
**Course:** B.Tech CSE (AI/ML)  
**Project:** Healthcare Management System

### Team Members

| Name | Role |
|---|---|
| Bittu Kumar | Team Leader |
| Dornala Abhijith | Team Member |
| Hemath Raj | Team Member |
| Nishant Pal | Team Member |

The team collaborates on project planning, frontend development, backend implementation, database integration, testing and documentation.

*Add each member's actual module contributions here before submission.*

---

## 16. Future Enhancements

- User authentication and role-based access.
- Improved dashboard and reporting.
- Additional input validation and security.
- Appointment notifications and reminders.
- Enhanced responsive user interface.
- Additional hospital management modules.

---

## 17. Conclusion

MedCare HMS provides a centralized platform for organizing essential hospital management activities, including patient records, doctor information, appointment booking and doctor schedule management.

The project demonstrates the integration of Java, Spring Boot, PostgreSQL, REST APIs, HTML, CSS, JavaScript and Electron.

It provides practical experience in software development, database integration, modular architecture, user interface design, version control and application deployment.

---

**Project Repository:**  
https://github.com/abhijithdornala-lang/Healthcare-Management-System

**Live Application:**  
https://healthcare-backend-mwjq.onrender.com/
