CREATE DATABASE IF NOT EXISTS hospital_management;
USE hospital_management;
CREATE TABLE IF NOT EXISTS patients (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(20),
    phone_number VARCHAR(15),
    disease VARCHAR(100),
    doctor_name VARCHAR(100),
    admission_date DATE,
    room_number VARCHAR(20),
    patient_status VARCHAR(30)
);
