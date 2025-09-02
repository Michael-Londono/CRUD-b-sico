CREATE DATABASE IF NOT EXISTS primerproyecto
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;

USE primerproyecto;

CREATE TABLE IF NOT EXISTS usuarios (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  apellido VARCHAR(100) NOT NULL,
  correo VARCHAR(150) NOT NULL UNIQUE,
  clave VARCHAR(255) NOT NULL,
  creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  actualizado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Inserto datos quemados para probar
INSERT INTO usuarios (nombre, apellido, correo, clave) VALUES
('Ana', 'Ruiz', 'ana@correo.com', '1234'),
('Carlos', 'López', 'carlos@correo.com', 'abcd'),
('María', 'Gómez', 'maria@correo.com', 'pass123');