# 🚀 Employee Management System

A modern Full Stack Employee Management System developed using **Angular**, **Spring Boot**, and **PostgreSQL**. This application allows administrators to manage employee records efficiently through a responsive web interface and secure REST APIs.

---

## 📌 Features

- 🔐 User Registration & Login
- 👨‍💼 Employee Management
- ➕ Add Employee
- ✏️ Update Employee Details
- ❌ Delete Employee
- 📋 View Employee List
- 👤 Employee Profile
- 📊 Dashboard
- 📈 Analytics
- 📱 Responsive Design
- 🌐 RESTful APIs
- 🗄 PostgreSQL Database
- ⚡ Spring Boot Backend
- 🎨 Angular Frontend

---

## 🛠 Tech Stack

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
- Java

### Database

- PostgreSQL

### Tools

- VS Code
- Eclipse IDE
- Postman
- Git
- GitHub

---

## 📂 Project Structure

```text
employee-management-system
│
├── EMS-Frontend
│   ├── src
│   ├── public
│   ├── angular.json
│   ├── package.json
│   └── ...
│
├── EMS-Backend
│   └── backend
│       ├── src
│       ├── pom.xml
│       └── ...
│
├── Screenshots
│   ├── Login_page.png
│   ├── Register_page.png
│   ├── Home_page(1).png
│   ├── Home_page(2).png
│   ├── Addemployee_page.png
│   ├── UpdateEmployee_page.png
│   ├── SuperadminDashboard_page.png
│   └── viewEmployee_oage.png
│
└── README.md
```

---

# ⚙️ Installation

## 1️⃣ Clone Repository

```bash
git clone https://github.com/KarunakarMohanta/employee-management-system.git

cd employee-management-system
```

---

## 2️⃣ Backend Setup

Go to backend folder

```bash
cd EMS-Backend/backend
```

Install dependencies

```bash
mvn clean install
```

Run Spring Boot

```bash
mvn spring-boot:run
```

Backend URL

```
http://localhost:8080
```

---

## 3️⃣ Frontend Setup

Open another terminal

```bash
cd EMS-Frontend
```

Install packages

```bash
npm install
```

Run Angular

```bash
ng serve
```

Frontend URL

```
http://localhost:4200
```

---

# 🗄 PostgreSQL Configuration

Update your **application.properties**

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/employeedb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

# 📡 REST API

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | /api/employees | Get All Employees |
| GET | /api/employees/{id} | Get Employee By ID |
| POST | /api/employees | Add Employee |
| PUT | /api/employees/{id} | Update Employee |
| DELETE | /api/employees/{id} | Delete Employee |

---

# 📸 Screenshots

##---

## 🏠 Home Page

![Home](Screenshots/Home_page(1).png)
![Home](Screenshots/Home_page(2).png)

---
## 📝 Register Page

![Register](Screenshots/Register_page.png) 

## 🔐 Login Page

![Login](Screenshots/Login_page.png)

---

## 📊 Dashboard

![Dashboard](Screenshots/SuperadminDashboard_page.png)

---

## ➕ Add Employee

![Add Employee](Screenshots/Addemployee_page.png)

---

## ✏️ Update Employee

![Update Employee](Screenshots/UpdateEmployee_page.png)

---

## 📋 Employee List

![Employee List](Screenshots/viewEmployee_oage.png)

---

# 🚀 Future Improvements

- Role Based Access
- Email Verification
- Forgot Password
- Search Employee
- Pagination
- Export PDF
- Export Excel
- Upload Employee Photo
- Dark Mode
- Docker Deployment
- CI/CD Pipeline

---

# 🤝 Contributing

Contributions are welcome!

1. Fork this repository

2. Create your feature branch

```bash
git checkout -b feature-name
```

3. Commit your changes

```bash
git commit -m "Add new feature"
```

4. Push your branch

```bash
git push origin feature-name
```

5. Open a Pull Request

---

# 👨‍💻 Author

## Karunakar Mohanta

🎓 B.Tech Computer Science Engineering

💻 Aspiring Software Engineer

### GitHub

https://github.com/KarunakarMohanta

### LinkedIn

https://www.linkedin.com/in/karunakar-mohanta-b74bb2375/

---

# ⭐ Support

If you like this project,

⭐ Star this repository.

🍴 Fork it.

📢 Share it with others.

---

# 📄 License

This project is created for educational and portfolio purposes.