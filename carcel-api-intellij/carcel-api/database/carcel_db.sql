CREATE DATABASE IF NOT EXISTS carcel_db;
USE carcel_db;

INSERT INTO pabellones (nombre, capacidad, tipo) VALUES
('Pabellón A', 100, 'Alta Seguridad'),
('Pabellón B', 150, 'Seguridad Media'),
('Pabellón C', 80, 'Mínima Seguridad');

INSERT INTO internos (nombre, apellido, documento, delito, fecha_ingreso, estado, pabellon_id) VALUES
('Carlos', 'Gómez', '123456789', 'Hurto', '2026-01-15', 'ACTIVO', 1),
('Andrés', 'Rodríguez', '987654321', 'Fraude', '2026-02-20', 'ACTIVO', 2);
