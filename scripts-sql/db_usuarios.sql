CREATE DATABASE IF NOT EXISTS db_usuarios;
USE db_usuarios;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(50) NOT NULL
);

INSERT INTO usuarios (nombre, email, password, rol) VALUES
('Harold Salvador', 'harold@helpdesk.com', '1234', 'ADMIN'),
('Camila Espinoza', 'camila@helpdesk.com', '1234', 'AGENTE'),
('Luis Torres', 'luis@helpdesk.com', '1234', 'CLIENTE');