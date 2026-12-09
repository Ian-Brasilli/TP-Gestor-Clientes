CREATE DATABASE IF NOT EXISTS gestor_clientes;
USE gestor_clientes;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    correo VARCHAR(100),
    domicilio VARCHAR(150),
    activo BOOLEAN DEFAULT TRUE, -- TRUE = Activo, FALSE = Eliminado (Baja lógica)
    fecha_alta TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- Auditoría
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP -- Auditoría
);

INSERT INTO clientes (nombre, apellido, documento, telefono, correo, domicilio, activo) 
VALUES 
('Lucía', 'Gómez', '30123456', '1145678901', 'lucia.gomez@email.com', 'Av. Corrientes 1234, CABA', TRUE),
('Carlos', 'Rodríguez', '28567890', '1156781234', 'carlos.rod@email.com', 'Calle Falsa 742, Springfield', TRUE),
('María Elena', 'Fernández', '35678901', '1167892345', 'maria.fer@email.com', 'Bv. San Juan 450, Córdoba', TRUE),
('Jorge', 'Pérez', '22345678', '1178903456', 'jorge.perez@email.com', 'San Martín 89, Mendoza', TRUE),
('A', 'B', '1234567', '1', 'a@b.co', 'C', TRUE);