# Employee Management System

A modern Full Stack Employee Management System built with **Angular**, **Spring Boot**, and **PostgreSQL**. The application allows users to securely manage employee records with a responsive interface and RESTful backend APIs.

---

## Features

- Employee Registration
- Employee Login
- Add Employee
- Update Employee Details
- Delete Employee
- View Employee List
- Employee Profile
- Dashboard
- Analytics Page
- Responsive UI
- REST API Integration
- PostgreSQL Database
- Spring Boot Backend
- Angular Frontend

---

## Tech Stack

### Frontend
- Angular 20+
- TypeScript
- HTML5
- CSS3
- Bootstrap

### Backend
- Spring Boot
- Spring MVC
- Spring Data JPA
- Maven

### Database
- PostgreSQL

### Tools
- Eclipse IDE
- VS Code
- Postman
- Git
- GitHub

---

## Project Structure

```
Employee-Management-System
│
├── frontend
│   ├── src
│   ├── app
│   ├── assets
│   └── angular.json
│
├── backend
│   ├── controller
│   ├── model
│   ├── repository
│   ├── service
│   ├── resources
│   └── pom.xml
│
└── README.md
```

---

## Backend Setup

Clone the repository

```bash
git clone https://github.com/KarunakarMohanta/employee-management-system/tree/main/EMS-Frontend
```

Go to backend

```bash
cd backend
```

Run Spring Boot

```bash
mvn spring-boot:run
```

Backend runs on

```
http://localhost:8080
```

---

## Frontend Setup

Go to frontend

```bash
cd frontend
```

Install dependencies

```bash
npm install
```

Run Angular

```bash
ng serve
```

Frontend runs on

```
http://localhost:4200
```

---

## PostgreSQL Configuration

Update your `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employeedb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/employees | Get All Employees |
| GET | /api/employees/{id} | Get Employee By ID |
| POST | /api/employees | Add Employee |
| PUT | /api/employees/{id} | Update Employee |
| DELETE | /api/employees/{id} | Delete Employee |

---

## Screenshots

### Login

(Add Screenshot)

### Register

(Add Screenshot)

### Dashboard

(Add Screenshot)

### Employee List

(Add Screenshot)

### Analytics

(Add Screenshot)

---

## Future Improvements

- JWT Authentication
- Role Based Access
- Email Verification
- Forgot Password
- File Upload
- Export Employee Data (PDF/Excel)
- Search & Filter
- Pagination
- Dark Mode

---

## Author

**Karunakar Mohanta**

B.Tech Computer Science Engineering

LinkedIn:
https://www.linkedin.com/in/karunakar-mohanta-b74bb2375/

GitHub:
https://github.com/KarunakarMohanta

---

## License

This project is developed for learning and portfolio purposes.