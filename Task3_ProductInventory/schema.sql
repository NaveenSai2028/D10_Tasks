CREATE DATABASE IF NOT EXISTS product_inventory;
USE product_inventory;
CREATE TABLE IF NOT EXISTS products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    brand VARCHAR(50),
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    supplier_name VARCHAR(100),
    availability BOOLEAN
);
