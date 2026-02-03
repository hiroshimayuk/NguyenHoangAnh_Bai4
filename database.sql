-- Create database if not exists
CREATE DATABASE IF NOT EXISTS bookstore;

USE bookstore;

-- Create category table
CREATE TABLE IF NOT EXISTS category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL
);

-- Create book table
CREATE TABLE IF NOT EXISTS book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    author VARCHAR(50) NOT NULL,
    price DOUBLE,
    category_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES category(id)
);
