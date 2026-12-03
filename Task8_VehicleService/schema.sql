CREATE DATABASE IF NOT EXISTS vehicle_service;
USE vehicle_service;
CREATE TABLE IF NOT EXISTS vehicle_services (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15),
    vehicle_number VARCHAR(30) NOT NULL,
    vehicle_model VARCHAR(100),
    service_type VARCHAR(100),
    service_charge DOUBLE,
    service_date DATE,
    service_status VARCHAR(30)
);
