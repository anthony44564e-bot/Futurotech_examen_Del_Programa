CREATE DATABASE IF NOT EXISTS asistencia;

USE asistencia;

CREATE TABLE IF NOT EXISTS registros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    tipo_marcacion VARCHAR(20),
    fecha_hora DATETIME
);

