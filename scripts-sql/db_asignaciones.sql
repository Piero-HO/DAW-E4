CREATE DATABASE IF NOT EXISTS db_asignaciones;
USE db_asignaciones;

CREATE TABLE IF NOT EXISTS asignaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_ticket BIGINT NOT NULL,
    id_agente BIGINT NOT NULL,
    fecha_asignacion DATETIME NOT NULL,
    estado VARCHAR(50) NOT NULL
);

INSERT INTO asignaciones (id_ticket, id_agente, fecha_asignacion, estado) VALUES
(1, 2, NOW(), 'EN_ATENCION'),
(2, 2, NOW(), 'PENDIENTE');