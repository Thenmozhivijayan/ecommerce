-- E-Commerce Database Schema
-- This file is for reference only. Spring Boot JPA will auto-create tables.

-- Create Database
CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- Users Table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Products Table
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    price DOUBLE NOT NULL,
    stock INT NOT NULL,
    category VARCHAR(50),
    image_url VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Cart Table
CREATE TABLE cart (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Orders Table
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Order Items Table
CREATE TABLE order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    price DOUBLE NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Sample Data for Testing

-- Insert Admin User (password: admin123)
INSERT INTO users (username, email, password, role) 
VALUES ('admin', 'admin@ecommerce.com', 'admin123', 'ADMIN');

-- Insert Regular User (password: user123)
INSERT INTO users (username, email, password, role) 
VALUES ('john_doe', 'john@example.com', 'user123', 'USER');

-- Insert Sample Products
INSERT INTO products (name, description, price, stock, category) VALUES
('Laptop', 'High-performance laptop with 16GB RAM', 899.99, 50, 'Electronics'),
('Smartphone', 'Latest 5G smartphone with 128GB storage', 699.99, 100, 'Electronics'),
('Headphones', 'Wireless noise-cancelling headphones', 199.99, 200, 'Electronics'),
('T-Shirt', 'Cotton casual t-shirt', 19.99, 500, 'Clothing'),
('Jeans', 'Denim jeans for men', 49.99, 300, 'Clothing'),
('Running Shoes', 'Comfortable running shoes', 79.99, 150, 'Footwear'),
('Backpack', 'Durable travel backpack', 39.99, 250, 'Accessories'),
('Watch', 'Stylish analog watch', 149.99, 80, 'Accessories');
