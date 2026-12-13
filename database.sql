CREATE DATABASE gestionbibliotheque;
USE gestionbibliotheque;
CREATE TABLE livre (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200),
    autor VARCHAR(150),
    yearPub INT
);