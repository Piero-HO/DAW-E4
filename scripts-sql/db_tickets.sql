CREATE DATABASE IF NOT EXISTS db_tickets;
USE db_tickets;

CREATE TABLE IF NOT EXISTS tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    descripcion VARCHAR(1000) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    id_usuario_creador BIGINT NOT NULL,
    fecha_creacion DATETIME NOT NULL
);

INSERT INTO tickets (titulo, descripcion, estado, id_usuario_creador, fecha_creacion) VALUES
('No puedo iniciar sesion', 'El sistema rechaza mi contraseña correcta', 'ABIERTO', 3, NOW()),
('Error al cargar reportes', 'La pantalla de reportes queda en blanco', 'EN_PROCESO', 3, NOW());