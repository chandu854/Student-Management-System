# Student Management System

## Project Overview
This project is a console-based Student Management System built using Java 17, MySQL 8, JDBC, and Maven. It follows a layered architecture with separate packages for model, DAO, service, database access, and menu handling. The application is suitable for a college mini-project and can also be used as a portfolio project.

## Features
- Add a new student
- View all students
- Search a student by ID
- Update student details
- Delete a student
- Exit the application

## Technologies Used
- Java 17
- MySQL 8
- JDBC
- Maven
- Console-based user interface

## Database Setup
1. Start MySQL Server.
2. Create a database named student_management.
3. Run the SQL script from database.sql.

Example:
```bash
mysql -u root -p < database.sql
```

## How to Run
1. Open the project folder.
2. Make sure MySQL is running.
3. Update the database credentials in src/main/java/com/sms/db/DBConnection.java if needed.
4. Run the following commands:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=com.sms.Main
```

## Sample Output
```text
====================================
      STUDENT MANAGEMENT SYSTEM
====================================
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student Details
5. Delete Student
6. Exit
====================================
Enter your choice:
```
