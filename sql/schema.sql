-- Creamos la base de datos.
CREATE DATABASE stockmanager;

-- Seleccionamos la base de datos.
USE stockmanager;

-- Creamos la tabla de productos.
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);