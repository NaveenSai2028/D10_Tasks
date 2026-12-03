CREATE DATABASE IF NOT EXISTS food_ordering;
USE food_ordering;
CREATE TABLE IF NOT EXISTS food_orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    food_name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    price DOUBLE NOT NULL,
    total_amount DOUBLE NOT NULL,
    order_status VARCHAR(30),
    order_date DATE
);
