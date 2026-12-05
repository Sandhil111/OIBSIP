CREATE DATABASE reservation_db;
USE reservation_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE trains (
    train_number INT PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL
);

CREATE TABLE reservations (
    pnr INT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    train_number INT NOT NULL,
    class_type VARCHAR(20) NOT NULL,
    journey_date DATE NOT NULL,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL,
    FOREIGN KEY (train_number) REFERENCES trains(train_number)
) AUTO_INCREMENT = 100001;

INSERT INTO users (username, password) VALUES ('admin', 'admin123');

INSERT INTO trains (train_number, train_name) VALUES
(12627, 'Karnataka Express'),
(12007, 'Shatabdi Express'),
(12608, 'Lalbagh Express');