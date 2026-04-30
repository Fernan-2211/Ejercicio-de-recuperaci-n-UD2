-- Creación de la base de datos
CREATE DATABASE IF NOT EXISTS cine;
USE cine;

-- Tabla de películas
CREATE TABLE IF NOT EXISTS pelicula (
    id INT AUTO_INCREMENT PRIMARY KEY,
    director VARCHAR(128) NOT NULL,
    titulo VARCHAR(128) NOT NULL,
    fecha DATETIME NOT NULL
);

-- Tabla de usuarios administradores
CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(64) NOT NULL UNIQUE,
    clave VARCHAR(255) NOT NULL
);
