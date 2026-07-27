CREATE DATABASE IF NOT EXISTS student_management;

USE student_management;

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL
);

INSERT INTO students (name, department, email, phone_number, cgpa) VALUES
('Aarav Sharma', 'Computer Science', 'aarav@example.com', '9876543210', 3.85),
('Meera Iyer', 'Information Technology', 'meera@example.com', '8765432109', 3.72),
('Rohan Verma', 'Electronics', 'rohan@example.com', '7654321098', 3.61),
('Sneha Patel', 'Mechanical', 'sneha@example.com', '6543210987', 3.78),
('Karan Singh', 'Civil', 'karan@example.com', '5432109876', 3.54),
('Pooja Rao', 'Computer Science', 'pooja@example.com', '4321098765', 3.92),
('Vikram Das', 'Electrical', 'vikram@example.com', '3210987654', 3.48),
('Nisha Malik', 'Business Administration', 'nisha@example.com', '2109876543', 3.66),
('Arjun Menon', 'Computer Science', 'arjun@example.com', '1098765432', 3.81),
('Divya Nair', 'Information Technology', 'divya@example.com', '0987654321', 3.75);
