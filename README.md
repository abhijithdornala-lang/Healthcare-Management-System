# Healthcare Management System

A web-based and desktop Healthcare Management System developed to simplify hospital operations, including patient management, doctor management, appointment booking, and doctor schedule management.

## Features

- Dashboard for an overview of hospital activities
- Patient management
- Doctor management
- Appointment booking and management
- Doctor schedule management
- REST API integration
- Desktop application using Electron

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java 17, Spring Boot |
| Database | PostgreSQL |
| Frontend | HTML, CSS, JavaScript |
| Build Tool | Maven |
| Desktop Application | Electron |
| Deployment | Render |
| Version Control | Git and GitHub |

## Project Architecture

The project follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains application business logic.
- **Repository:** Communicates with the database.
- **Entity:** Represents database tables.
- **DTO:** Transfers data between application layers.
- **Frontend:** Provides the user interface.

## Project Structure

```text
Healthcare-Management-System/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   ├── pom.xml
│   └── Dockerfile
│
├── frontend/
│   ├── index.html
│   ├── css/
│   └── js/
│
├── database/
│   └── healthcare_management.sql
│
├── desktop/
│   ├── main.js
│   └── package.json
│
└── README.md
```

## Database

The application uses PostgreSQL for storing and managing hospital-related data.

Main database tables:

- Patients
- Doctors
- Doctor Schedules
- Appointments

The SQL schema and sample data are available in:

`database/healthcare_management.sql`

**Note:** The SQL script contains DROP TABLE statements. Use it only with a fresh or test database, never on a production database containing important data.

## Backend Configuration

Configure the following environment variables before running the backend:

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://your-host:5432/your-database
SPRING_DATASOURCE_USERNAME=your-username
SPRING_DATASOURCE_PASSWORD=your-password
```

Replace the placeholders with your own database credentials in your local environment or Render environment variables.

**Security:** Never upload actual database passwords or credentials to GitHub.

Do not commit database passwords or other private credentials to GitHub.

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/abhijithdornala-lang/Healthcare-Management-System.git
```

### 2. Run the Backend

```bash
cd Healthcare-Management-System/backend
mvn spring-boot:run
```

### 3. Run the Desktop Application

Open another terminal:

```bash
cd Healthcare-Management-System/desktop
npm install
npm start
```

To build the Windows installer, use:

```bash
npm run dist
```

## Deployment

The backend is deployed using Render.

Backend URL:

https://healthcare-backend-mwjq.onrender.com

## Project Objective

The main objective of this project is to develop a simple and user-friendly healthcare management application that helps organize patient information, doctor details, appointments, and doctor schedules.

## Future Enhancements

- Improved dashboard functionality
- Additional validation and security
- Enhanced user interface
- More hospital management features

## Project Information

**Project Name:** Healthcare Management System  
**Project Type:** College Mini Project  
**Backend:** Spring Boot  
**Database:** PostgreSQL  
**Desktop Framework:** Electron
