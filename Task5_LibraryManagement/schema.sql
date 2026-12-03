CREATE DATABASE IF NOT EXISTS library_management;
USE library_management;
CREATE TABLE IF NOT EXISTS books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_title VARCHAR(150) NOT NULL,
    author_name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    publisher VARCHAR(100),
    price DOUBLE,
    total_copies INT NOT NULL,
    available_copies INT NOT NULL
);
