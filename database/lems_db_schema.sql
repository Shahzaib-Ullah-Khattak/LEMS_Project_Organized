-- Laboratory Equipment Management System (LEMS)
-- Schema aligned with the Java classes in src/.
-- Safe for an existing database: CREATE IF NOT EXISTS does not delete existing data.

CREATE DATABASE IF NOT EXISTS lems_db;
USE lems_db;

CREATE TABLE IF NOT EXISTS students (
    student_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS equipment (
    equipment_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(100),
    total_quantity INT NOT NULL DEFAULT 0,
    available_quantity INT NOT NULL DEFAULT 0,
    equipment_condition VARCHAR(30) DEFAULT 'Good',
    location VARCHAR(150),
    description TEXT,
    CONSTRAINT chk_equipment_total CHECK (total_quantity >= 0),
    CONSTRAINT chk_equipment_available CHECK (available_quantity >= 0 AND available_quantity <= total_quantity)
);

CREATE TABLE IF NOT EXISTS borrow_requests (
    request_id INT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    equipment_id INT NOT NULL,
    priority INT NOT NULL DEFAULT 1,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    request_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_request_student FOREIGN KEY (student_id) REFERENCES students(student_id),
    CONSTRAINT fk_request_equipment FOREIGN KEY (equipment_id) REFERENCES equipment(equipment_id)
);

CREATE TABLE IF NOT EXISTS penalties (
    penalty_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    reason TEXT,
    status VARCHAR(30) DEFAULT 'PENDING',
    penalty_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_penalty_student FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE IF NOT EXISTS request_history (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    request_id INT NOT NULL,
    action VARCHAR(30) NOT NULL,
    reason TEXT,
    performed_by VARCHAR(100),
    action_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_history_request FOREIGN KEY (request_id) REFERENCES borrow_requests(request_id)
);

CREATE TABLE IF NOT EXISTS activity_history (
    activity_id INT AUTO_INCREMENT PRIMARY KEY,
    activity TEXT NOT NULL,
    performed_by VARCHAR(100),
    activity_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
