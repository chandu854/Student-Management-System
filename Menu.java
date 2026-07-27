package com.sms.util;

import com.sms.model.Student;
import com.sms.service.StudentService;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void showMainMenu() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudentById();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting Student Management System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addStudent() {
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter department: ");
            String department = scanner.nextLine();
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter phone number: ");
            String phoneNumber = scanner.nextLine();
            System.out.print("Enter CGPA: ");
            double cgpa = Double.parseDouble(scanner.nextLine());

            Student student = new Student();
            student.setName(name);
            student.setDepartment(department);
            student.setEmail(email);
            student.setPhoneNumber(phoneNumber);
            student.setCgpa(cgpa);

            studentService.addStudent(student);
            System.out.println("Student added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid CGPA. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        try {
            List<Student> students = studentService.getAllStudents();
            if (students.isEmpty()) {
                System.out.println("No students found.");
                return;
            }
            System.out.println("\nStudent List");
            System.out.printf("%-8s %-20s %-15s %-25s %-15s %-6s%n", "ID", "Name", "Department", "Email", "Phone", "CGPA");
            System.out.println("---------------------------------------------------------------");
            for (Student student : students) {
                System.out.println(student);
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void searchStudentById() {
        try {
            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            Student student = studentService.getStudentById(id);
            if (student == null) {
                System.out.println("Student not found.");
            } else {
                System.out.println("Student Details:");
                System.out.println("ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.println("Department: " + student.getDepartment());
                System.out.println("Email: " + student.getEmail());
                System.out.println("Phone: " + student.getPhoneNumber());
                System.out.println("CGPA: " + student.getCgpa());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a numeric value.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        try {
            System.out.print("Enter student ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            Student existingStudent = studentService.getStudentById(id);
            if (existingStudent == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.print("Enter new name (current: " + existingStudent.getName() + "): ");
            String name = scanner.nextLine();
            if (name.isBlank()) {
                name = existingStudent.getName();
            }
            System.out.print("Enter new department (current: " + existingStudent.getDepartment() + "): ");
            String department = scanner.nextLine();
            if (department.isBlank()) {
                department = existingStudent.getDepartment();
            }
            System.out.print("Enter new email (current: " + existingStudent.getEmail() + "): ");
            String email = scanner.nextLine();
            if (email.isBlank()) {
                email = existingStudent.getEmail();
            }
            System.out.print("Enter new phone number (current: " + existingStudent.getPhoneNumber() + "): ");
            String phoneNumber = scanner.nextLine();
            if (phoneNumber.isBlank()) {
                phoneNumber = existingStudent.getPhoneNumber();
            }
            System.out.print("Enter new CGPA (current: " + existingStudent.getCgpa() + "): ");
            String cgpaInput = scanner.nextLine();
            double cgpa = existingStudent.getCgpa();
            if (!cgpaInput.isBlank()) {
                cgpa = Double.parseDouble(cgpaInput);
            }

            Student updatedStudent = new Student();
            updatedStudent.setId(id);
            updatedStudent.setName(name);
            updatedStudent.setDepartment(department);
            updatedStudent.setEmail(email);
            updatedStudent.setPhoneNumber(phoneNumber);
            updatedStudent.setCgpa(cgpa);

            studentService.updateStudent(updatedStudent);
            System.out.println("Student updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        try {
            System.out.print("Enter student ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            Student existingStudent = studentService.getStudentById(id);
            if (existingStudent == null) {
                System.out.println("Student not found.");
                return;
            }
            studentService.deleteStudent(id);
            System.out.println("Student deleted successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a numeric value.");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
