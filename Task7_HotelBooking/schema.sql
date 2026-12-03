CREATE DATABASE IF NOT EXISTS hotel_management;
USE hotel_management;
CREATE TABLE IF NOT EXISTS bookings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    room_number VARCHAR(20) NOT NULL,
    room_type VARCHAR(50),
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    number_of_guests INT,
    booking_status VARCHAR(30)
);
