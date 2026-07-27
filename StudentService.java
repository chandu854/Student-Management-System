package com.sms.service;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;

import java.sql.SQLException;
import java.util.List;

public class StudentService {
    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public void addStudent(Student student) throws SQLException {
        validateStudent(student);
        studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0.");
        }
        return studentDAO.getStudentById(id);
    }

    public void updateStudent(Student student) throws SQLException {
        validateStudent(student);
        studentDAO.updateStudent(student);
    }

    public void deleteStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0.");
        }
        studentDAO.deleteStudent(id);
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student data cannot be null.");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (student.getDepartment() == null || student.getDepartment().trim().isEmpty()) {
            throw new IllegalArgumentException("Department is required.");
        }
        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email must be valid.");
        }
        if (student.getPhoneNumber() == null || student.getPhoneNumber().length() < 10) {
            throw new IllegalArgumentException("Phone number must be at least 10 digits.");
        }
        if (student.getCgpa() < 0.0 || student.getCgpa() > 4.0) {
            throw new IllegalArgumentException("CGPA must be between 0.0 and 4.0.");
        }
    }
}
