use coresa_db;-- 1. Insertar roles (Administrador y Cajero)
INSERT INTO rol (nombre_rol, descripcion, estado) 
VALUES 
('Administrador', 'Control total del sistema POS y configuración', 'Activo'),
('Cajero', 'Acceso exclusivo al módulo de ventas y caja', 'Activo');