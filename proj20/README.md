# 🎓 Student Management System Using Java

## 📌 Project Description

The Student Management System is a Java-based application designed
to manage student information.

The application allows the user to add, search, display and delete
student records.

It also calculates the average marks and assigns a grade based on
the student's performance.

The project demonstrates Java Object-Oriented Programming concepts
and basic data management using ArrayList.

## 🎯 Objectives

- Manage student records.
- Add new students.
- Search students using Student ID.
- Delete student records.
- Display all students.
- Calculate average marks.
- Generate student grades.
- Perform unit testing using JUnit.

## ⭐ Features

- Add student
- Search student
- Delete student
- Display all students
- Student count
- Average marks calculation
- Grade calculation
- Duplicate ID detection
- JUnit testing

## 🛠️ Technologies

- Java
- Object-Oriented Programming
- ArrayList
- JUnit 5
- Git
- GitHub

## 📁 Project Structure

    student-management-system/
    │
    ├── README.md
    │
    ├── src/
    │   ├── Student.java
    │   ├── StudentManager.java
    │   └── Main.java
    │
    ├── test/
    │   └── StudentManagerTest.java
    │
    ├── simulation/
    │   └── sample_output.txt
    │
    └── docs/
        └── class_diagram.png

## ⚙️ System Functions

### 1. Add Student

The user enters:

- Student ID
- Student name
- Department
- Age
- Subject marks

The system stores the student information.

### 2. Search Student

The user enters the Student ID.

The system searches the student database and displays the
corresponding student information.

### 3. Display Students

The system displays all registered students.

### 4. Delete Student

The user enters the Student ID.

The corresponding student record is removed.

### 5. Average Marks

The average is calculated using:

    Average = (Subject1 + Subject2 + Subject3) / 3

### 6. Grade Calculation

| Average | Grade |
|---------|-------|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| Below 60 | F |

## 🧪 Testing

Java projects normally use unit tests instead of hardware-style
Verilog testbenches.

JUnit 5 is used to test:

- Adding students
- Duplicate student IDs
- Searching students
- Deleting students
- Average calculation
- Grade calculation

## ▶️ Compile and Run

Navigate to the src directory:

    cd src

Compile:

    javac *.java

Run:

    java Main

## 🧪 Unit Testing

The test class is:

    test/StudentManagerTest.java

The tests can be executed using:

- IntelliJ IDEA
- Eclipse
- VS Code
- Maven
- Gradle

## 🧪 Example Test Results

    testAddStudent       PASSED
    testDuplicateStudent PASSED
    testSearchStudent   PASSED
    testDeleteStudent   PASSED
    testAverageMarks    PASSED
    testGrade           PASSED

## 🧠 OOP Concepts Used

### Encapsulation

Student information is stored using private variables.

### Classes and Objects

The project uses:

    Student
    StudentManager

### Constructors

Student objects are initialized using constructors.

### ArrayList

Student records are stored using Java ArrayList.

### Methods

Operations such as:

    addStudent()
    findStudent()
    deleteStudent()
    getAverage()
    getGrade()

are implemented using methods.

## 🚀 Future Improvements

The project can be extended with:

- MySQL database
- JDBC
- Login system
- Admin dashboard
- GUI using JavaFX
- Swing GUI
- Student attendance
- Subject management
- Fee management
- Report generation
- PDF marksheet generation
- REST API
- Web-based interface

## 🎓 Educational Purpose

This project is suitable for learning:

- Java programming
- Object-oriented programming
- Data structures
- Unit testing
- Git and GitHub
- Software development

## License

MIT License