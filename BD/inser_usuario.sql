use coresa_db;
-- 1. Insertar usuarios 
-- Nota: En password_hash usamos el texto plano '1234' para coincidir con tu lógica de prueba actual.
-- El id_rol '1' corresponde al Administrador y el '2' al Cajero.

INSERT INTO usuario (nombre, apellido, documento, correo, telefono, username, password_hash, estado, id_rol) 
VALUES 
('Yessica', 'Hincapié', '1122334455', 'admin@coresa.com', '3001234567', 'admin', '1234', 'Activo', 1),
('David', 'Díaz', '9988776655', 'cajero@coresa.com', '3109876543', 'cajero01', '1234', 'Activo', 2);