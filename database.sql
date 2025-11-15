
CREATE DATABASE inventorydb;
USE inventorydb;

CREATE TABLE suppliers(
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(100),
    contact VARCHAR(50)
);

CREATE TABLE items(
    item_id INT PRIMARY KEY,
    name VARCHAR(100),
    category VARCHAR(50),
    supplier_id INT,
    stock INT,
    price DOUBLE
);
