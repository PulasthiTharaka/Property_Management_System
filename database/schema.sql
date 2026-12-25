-- Rebuilt from the queries in the code; the original database script was lost.
CREATE DATABASE IF NOT EXISTS property_management_system CHARACTER SET utf8mb4;
USE property_management_system;

CREATE TABLE IF NOT EXISTS admin (
  id            INT AUTO_INCREMENT PRIMARY KEY,
  name          VARCHAR(100) NOT NULL UNIQUE,
  email         VARCHAR(150) NOT NULL,
  nic           VARCHAR(12)  NOT NULL,
  phone         CHAR(10)     NOT NULL,
  password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS sell (
  id    INT AUTO_INCREMENT PRIMARY KEY,
  type  VARCHAR(50)    NOT NULL,
  size  VARCHAR(50)    NOT NULL,
  city  VARCHAR(100)   NOT NULL,
  near  VARCHAR(150),
  price DECIMAL(14, 2) NOT NULL,
  INDEX idx_sell_type (type)
);
