CREATE DATABASE IF NOT EXISTS bank_management;
USE bank_management;
CREATE TABLE IF NOT EXISTS bank_accounts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    account_holder_name VARCHAR(100) NOT NULL,
    account_number VARCHAR(30) UNIQUE NOT NULL,
    account_type VARCHAR(30),
    branch_name VARCHAR(100),
    balance DECIMAL(12,2) NOT NULL,
    phone_number VARCHAR(15),
    account_status VARCHAR(30)
);
