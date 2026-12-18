## Hospital Pharmacy Management System

A web-based hospital pharmacy management application built with **Java 17 and Spring Boot**. The system helps manage staff, patients, medications, inventory, prescriptions, and medication dispensing through role-based access control.

## Project Overview

The Hospital Pharmacy Management System is designed to organize pharmacy operations within a hospital environment. It provides separate dashboards and permissions for administrators, doctors, and pharmacists.

The application also includes inventory tracking, prescription management, operation logging, secure authentication, and automated welcome emails for newly registered staff.

## Features

- **Staff Management:** Register staff members and assign roles.
- **Patient Management:** Register patients, update patient information, and associate patients with their registering doctors.
- **Medication Management:** Add and manage medications, dosage forms, and concentrations.
- **Inventory Management:** Manage medication batches, stock quantities, and expiration dates.
- **Prescription Management:** Create prescriptions, add medications, update instructions, and cancel prescriptions.
- **Medication Dispensing:** Dispense prescribed medications while checking batch expiration dates and stock availability.
- **Operation Logging:** Track important system operations for accountability.
- **Email Notifications:** Automatically send welcome emails to newly registered staff.
- **Security:** BCrypt password hashing, authentication, and role-based authorization.

## User Roles and Permissions

| Role | Permissions |
|---|---|
| ADMIN | Manage staff, medications, and medication batches. |
| DOCTOR | Register and update patients, create prescriptions, and manage pending prescription items. |
| PHARMACIST | View prescriptions and dispense medications using available batches. |

## Technologies Used

- **Language:** Java 17
- **Framework:** Spring Boot
- **Database:** H2 Database
- **Persistence:** Spring Data JPA and Hibernate
- **Security:** Spring Security and BCrypt
- **Frontend:** Thymeleaf, HTML, CSS, JavaScript
- **Email:** Spring Boot Mail and Gmail SMTP
- **Build Tool:** Maven

## Project Structure

```text
pharmacy/
├── src/
│   ├── main/
│   │   ├── java/com/hospital/pharmacy/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── DTO/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
└── README.md
```

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 17
- Git
- Internet connection for Maven dependency downloads

### 1. Clone the repository

```bash
git clone https://github.com/mShamlol/hospital-pharmacy-management-system.git
```

### 2. Navigate to the project directory

```bash
cd hospital-pharmacy-management-system
```

### 3. Configure environment variables

The application uses environment variables to protect database and email credentials.

Configure the following variables before running the application:

| Variable | Purpose |
|---|---|
| `DB_PASSWORD` | H2 database password |
| `GMAIL_USERNAME` | Gmail account used to send emails |
| `GMAIL_APP_PASSWORD` | Gmail application password |

Never commit actual credentials or application passwords to GitHub.

### 4. Run the application

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

### 5. Open the application

Visit:

```text
http://localhost:8080
```

The H2 database console is available at:

```text
http://localhost:8080/h2-console
```

## Database

The application uses an H2 file-based database for persistent local storage.

Database schema management is handled through Hibernate and Spring Data JPA.

## Security

- Passwords are stored using BCrypt hashing.
- Spring Security handles authentication and authorization.
- Access to application features is restricted according to staff roles.
- Sensitive configuration values are supplied through environment variables.

## Future Improvements

- Improve automated testing and test coverage.
- Add more advanced reporting and analytics.
- Improve the user interface and dashboard visualizations.
- Introduce additional inventory notifications.

## Author

**Mohammed Hossam**

GitHub: [@mShamlol](https://github.com/mShamlol)
