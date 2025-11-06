CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    date_of_birth VARCHAR(20),
    gender VARCHAR(10),
    address TEXT,
    doctor_name VARCHAR(100),
    slot VARCHAR(50),
    reason TEXT
);