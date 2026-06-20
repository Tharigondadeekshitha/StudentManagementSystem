# Student Management System 🎓

A console-based Java application designed to efficiently manage student records using JDBC and MySQL. This project provides a menu-driven interface that allows users to perform CRUD operations, search students, generate branch-wise reports, and identify top-performing students based on CGPA.

## ✨ Features

- **Student Record Management:** Add, view, update, and delete student records.
- **Search Functionality:** Search students by Student ID or Name.
- **Top Performers:** Display the top 5 students based on CGPA.
- **Branch-wise Reports:** Generate reports for students belonging to a specific branch.
- **Database Connectivity:** Integrated with MySQL using JDBC.
- **Exception Handling:** Handles invalid inputs and database-related errors efficiently.

## 🛠️ Tech Stack

- **Programming Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC
- **IDE:** Eclipse / IntelliJ IDEA
- **Database Tool:** MySQL Workbench

## 🚀 Getting Started

Follow these instructions to run the project on your local machine.

### Prerequisites

Ensure you have the following installed:

- Java JDK 8 or above
- MySQL Server
- MySQL Workbench
- Eclipse IDE or IntelliJ IDEA
- MySQL JDBC Driver

### Installation

#### 1. Clone the Repository

```bash
git clone https://github.com/your-username/student-management-system.git
```

#### 2. Create the Database

```sql
CREATE DATABASE student_management;
USE student_management;
```

#### 3. Create the Student Table

```sql
CREATE TABLE student (
    student_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    year INT NOT NULL,
    email VARCHAR(100) UNIQUE,
    cgpa DECIMAL(3,2)
);
```

#### 4. Configure Database Connection

```java
String url = "jdbc:mysql://localhost:3306/student_management";
String username = "root";
String password = "your_password";
```

#### 5. Run the Application

Compile and execute the `Main.java` file from your IDE.

## 📂 Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── DBConnection.java
│
├── database/
│   └── student_management.sql
│
├── README.md
└── .gitignore
```

## 📋 Available Operations

1. Add Student
2. View All Students
3. Update Student Details
4. Delete Student
5. Search Student by ID
6. Search Student by Name
7. Display Top 5 Students by CGPA
8. Generate Branch-wise Student Report
9. Exit

## 🎯 Learning Outcomes

- JDBC Connectivity
- CRUD Operations
- PreparedStatement and ResultSet Handling
- Exception Handling
- MySQL Integration with Java
- Database Design Concepts

## 🔮 Future Enhancements

- GUI using Java Swing or JavaFX
- User Authentication System
- Export Reports to PDF/Excel
- Advanced Search and Filtering
- Spring Boot Integration

## 👩‍💻 Author

**Tharigonda Deekshitha**

Aspiring Java Developer | Java | JDBC | MySQL | Data Structures & Algorithms

## ⭐ Support

If you found this project useful, consider giving it a star on GitHub!