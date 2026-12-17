CREATE DATABASE IF NOT EXISTS doctor_management;
USE doctor_management;

CREATE TABLE IF NOT EXISTS admins (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS doctors (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  specialization VARCHAR(100) NOT NULL,
  qualification VARCHAR(100),
  experience INT DEFAULT 0,
  consultation_fee DECIMAL(10,2) DEFAULT 0,
  availability VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS patients (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(120) UNIQUE NOT NULL,
  password VARCHAR(100) NOT NULL,
  phone VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS appointments (
  id INT PRIMARY KEY AUTO_INCREMENT,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  appointment_date DATE NOT NULL,
  appointment_time VARCHAR(20) NOT NULL,
  reason VARCHAR(500),
  status VARCHAR(20) DEFAULT 'PENDING',
  CONSTRAINT fk_appointment_patient FOREIGN KEY (patient_id) REFERENCES patients(id),
  CONSTRAINT fk_appointment_doctor FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- Demo admin login: admin / admin123
INSERT IGNORE INTO admins(username,password) VALUES ('admin','admin123');

INSERT INTO doctors(name,specialization,qualification,experience,consultation_fee,availability)
SELECT 'Dr. Arun Kumar','Cardiology','MBBS, MD',8,600,'Mon-Fri 10 AM - 2 PM'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name='Dr. Arun Kumar');
INSERT INTO doctors(name,specialization,qualification,experience,consultation_fee,availability)
SELECT 'Dr. Priya Sharma','Dermatology','MBBS, DDVL',5,500,'Mon-Sat 4 PM - 7 PM'
WHERE NOT EXISTS (SELECT 1 FROM doctors WHERE name='Dr. Priya Sharma');
