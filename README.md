# 🎓 Student Management System

A comprehensive Java-based Student Management System built with Spring Boot for efficient management of student records, courses, and academic information.

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/op2624685-sys/studentManagmentSystem.svg)](https://github.com/op2624685-sys/studentManagmentSystem/stargazers)

---

## 📋 Table of Contents

- [About The Project](#about-the-project)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
- [Usage](#usage)
- [API Documentation](#api-documentation)
- [Project Structure](#project-structure)
- [Screenshots](#screenshots)
- [Roadmap](#roadmap)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)
- [Acknowledgments](#acknowledgments)

---

## 📖 About The Project

The Student Management System is a robust web application designed to streamline the administrative tasks of educational institutions. It provides a centralized platform for managing student information, course enrollment, attendance tracking, and academic performance monitoring.

### Why This Project?

- **Efficiency**: Automates manual administrative tasks
- **Accessibility**: Web-based interface accessible from anywhere
- **Scalability**: Built to handle growing student populations
- **Data Security**: Secure storage and management of sensitive student information

---

## ✨ Features

### Core Functionalities

- 📚 **Student Management**
  - Add, edit, and delete student records
  - Search and filter students by various criteria
  - Student profile with complete academic history

- 📝 **Course Management**
  - Create and manage courses
  - Assign teachers to courses
  - Track course enrollment

- 📊 **Grade Management**
  - Record and update student grades
  - Generate grade reports
  - Calculate GPA automatically

- 📅 **Attendance Tracking**
  - Mark daily attendance
  - Generate attendance reports
  - Monitor attendance patterns

- 🔍 **Advanced Search & Filtering**
  - Search students by name, ID, or department
  - Filter by enrollment status, course, or semester

- 📈 **Reports & Analytics**
  - Performance analytics dashboard
  - Exportable reports in PDF/Excel format
  - Statistical insights on student performance

- 🔐 **User Authentication & Authorization**
  - Secure login system
  - Role-based access control (Admin, Teacher, Student)
  - Password encryption

---

## 🛠️ Technologies Used

### Backend
- **Java 17+** - Programming Language
- **Spring Boot 3.x** - Application Framework
- **Spring Data JPA** - Data Access Layer
- **Spring Security** - Authentication & Authorization
- **Hibernate** - ORM Framework

### Database
- **MySQL** / **PostgreSQL** / **H2** - Relational Database

### Build Tool
- **Maven** - Dependency Management & Build Automation

### Additional Tools
- **Lombok** - Boilerplate Code Reduction
- **Validation API** - Input Validation
- **Thymeleaf** / **REST API** - Frontend Integration

---

## 🚀 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine.

### Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK) 17 or higher**
  ```bash
  java -version
  ```

- **Maven 3.6+**
  ```bash
  mvn -version
  ```

- **MySQL 8.0+** (or your preferred database)
  ```bash
  mysql --version
  ```

- **Git**
  ```bash
  git --version
  ```

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/op2624685-sys/studentManagmentSystem.git
   cd studentManagmentSystem
   ```

2. **Configure Database**
   
   Create a MySQL database:
   ```sql
   CREATE DATABASE student_management_db;
   ```

   Update `src/main/resources/application.properties`:
   ```properties
   # Database Configuration
   spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

   # JPA/Hibernate Configuration
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

   # Server Configuration
   server.port=8080
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR file:
   ```bash
   java -jar target/studentManagmentSystem-0.0.1-SNAPSHOT.jar
   ```

5. **Access the application**
   
   Open your browser and navigate to:
   ```
   http://localhost:8080
   ```

---

## 💡 Usage

### Default Login Credentials

**Admin Account:**
- Username: `admin`
- Password: `admin123`

**Teacher Account:**
- Username: `teacher`
- Password: `teacher123`

**Student Account:**
- Username: `student`
- Password: `student123`

> ⚠️ **Note:** Please change these default credentials after first login.

### Basic Operations

1. **Adding a New Student**
   - Navigate to Students → Add New Student
   - Fill in required information
   - Click "Save"

2. **Enrolling in a Course**
   - Go to Courses → Enroll
   - Select student and course
   - Confirm enrollment

3. **Recording Attendance**
   - Navigate to Attendance → Mark Attendance
   - Select date and course
   - Mark present/absent for each student

---

## 📡 API Documentation

### Student Endpoints

| Method | Endpoint | Description | Authorization |
|--------|----------|-------------|---------------|
| GET | `/api/students` | Get all students | Admin, Teacher |
| GET | `/api/students/{id}` | Get student by ID | Admin, Teacher, Student |
| POST | `/api/students` | Create new student | Admin |
| PUT | `/api/students/{id}` | Update student | Admin |
| DELETE | `/api/students/{id}` | Delete student | Admin |

### Course Endpoints

| Method | Endpoint | Description | Authorization |
|--------|----------|-------------|---------------|
| GET | `/api/courses` | Get all courses | All |
| GET | `/api/courses/{id}` | Get course by ID | All |
| POST | `/api/courses` | Create new course | Admin |
| PUT | `/api/courses/{id}` | Update course | Admin |
| DELETE | `/api/courses/{id}` | Delete course | Admin |

### Example API Request

**Create a new student:**
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "dateOfBirth": "2005-05-15",
    "department": "Computer Science",
    "enrollmentYear": 2024
  }'
```

**Response:**
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "studentId": "STU2024001",
  "status": "ACTIVE",
  "createdAt": "2024-02-09T10:30:00"
}
```

---

## 📁 Project Structure

```
studentManagmentSystem/
├── .mvn/                           # Maven wrapper files
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── student/
│   │   │           └── management/
│   │   │               ├── StudentManagementApplication.java
│   │   │               ├── controller/          # REST Controllers
│   │   │               │   ├── StudentController.java
│   │   │               │   ├── CourseController.java
│   │   │               │   └── GradeController.java
│   │   │               ├── model/               # Entity Classes
│   │   │               │   ├── Student.java
│   │   │               │   ├── Course.java
│   │   │               │   ├── Grade.java
│   │   │               │   └── User.java
│   │   │               ├── repository/          # JPA Repositories
│   │   │               │   ├── StudentRepository.java
│   │   │               │   ├── CourseRepository.java
│   │   │               │   └── GradeRepository.java
│   │   │               ├── service/             # Business Logic
│   │   │               │   ├── StudentService.java
│   │   │               │   ├── CourseService.java
│   │   │               │   └── GradeService.java
│   │   │               ├── dto/                 # Data Transfer Objects
│   │   │               ├── config/              # Configuration Classes
│   │   │               │   └── SecurityConfig.java
│   │   │               └── exception/           # Custom Exceptions
│   │   └── resources/
│   │       ├── application.properties           # App Configuration
│   │       ├── static/                          # Static Resources
│   │       └── templates/                       # HTML Templates
│   └── test/
│       └── java/                                # Unit Tests
├── .gitignore
├── mvnw                                         # Maven Wrapper (Unix)
├── mvnw.cmd                                     # Maven Wrapper (Windows)
├── pom.xml                                      # Maven Configuration
└── README.md                                    # This file
```

---

## 🗺️ Roadmap

- [x] Basic CRUD operations for students
- [x] Course management
- [x] Grade tracking
- [ ] Email notifications
- [ ] SMS alerts for attendance
- [ ] Mobile application (Android/iOS)
- [ ] Advanced analytics dashboard
- [ ] Integration with payment gateway
- [ ] Multi-language support
- [ ] Export to CSV/Excel
- [ ] Bulk upload via Excel

See the [open issues](https://github.com/op2624685-sys/studentManagmentSystem/issues) for a full list of proposed features and known issues.

---

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

### How to Contribute

1. **Fork the Project**
2. **Create your Feature Branch**
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. **Commit your Changes**
   ```bash
   git commit -m 'Add some AmazingFeature'
   ```
4. **Push to the Branch**
   ```bash
   git push origin feature/AmazingFeature
   ```
5. **Open a Pull Request**

### Contribution Guidelines

- Write clear, concise commit messages
- Follow the existing code style
- Add unit tests for new features
- Update documentation as needed
- Ensure all tests pass before submitting

---

## 📄 License

Distributed under the MIT License. See `LICENSE` file for more information.

---

## 📞 Contact

**Project Maintainer:** Om Prakash

- GitHub: [@op2624685-sys](https://github.com/op2624685-sys)
- Email: Op2624685@gmail.com

**Project Link:** [https://github.com/op2624685-sys/studentManagmentSystem](https://github.com/op2624685-sys/studentManagmentSystem)

---

## 🙏 Acknowledgments

### Resources & Inspiration

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Baeldung Spring Tutorials](https://www.baeldung.com/spring-tutorial)
- [Stack Overflow Community](https://stackoverflow.com/)
- [GitHub Student Developer Pack](https://education.github.com/pack)

### Libraries & Tools

- [Spring Framework](https://spring.io/)
- [Hibernate ORM](https://hibernate.org/)
- [MySQL](https://www.mysql.com/)
- [Maven](https://maven.apache.org/)
- [Lombok](https://projectlombok.org/)

---

<div align="center">

### ⭐ Star this repository if you find it helpful!

Made with ❤️ by [op2624685-sys](https://github.com/op2624685-sys)

</div>
