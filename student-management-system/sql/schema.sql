CREATE DATABASE IF NOT EXISTS sms_db;
USE sms_db;

CREATE TABLE IF NOT EXISTS admin (
  id            INT AUTO_INCREMENT PRIMARY KEY,
  username      VARCHAR(50)  NOT NULL UNIQUE,
  password_hash VARCHAR(64)  NOT NULL
);

CREATE TABLE IF NOT EXISTS student (
  student_id    INT AUTO_INCREMENT PRIMARY KEY,
  name          VARCHAR(100) NOT NULL,
  age           INT          NOT NULL,
  gender        VARCHAR(10)  NOT NULL,
  email         VARCHAR(100) NOT NULL UNIQUE,
  mobile        VARCHAR(15)  NOT NULL,
  course        VARCHAR(50)  NOT NULL,
  address       VARCHAR(255) NOT NULL,
  username      VARCHAR(50)  NOT NULL UNIQUE,
  password_hash VARCHAR(64)  NOT NULL
);

-- Default admin: username = admin, password = admin123 (stored as SHA-256 hash)
INSERT INTO admin (username, password_hash) VALUES ('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9');
