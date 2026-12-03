CREATE DATABASE IF NOT EXISTS course_enrollment;
USE course_enrollment;
CREATE TABLE IF NOT EXISTS enrollments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    trainer_name VARCHAR(100),
    course_fee DOUBLE NOT NULL,
    amount_paid DOUBLE,
    enrollment_date DATE,
    enrollment_status VARCHAR(30)
);
