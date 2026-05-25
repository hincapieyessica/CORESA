CREATE DATABASE IF NOT EXISTS coresa_db CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci; 
USE coresa_db; 

CREATE TABLE rol ( 
    id_rol INT AUTO_INCREMENT PRIMARY KEY, 
    nombre_rol VARCHAR(50) NOT NULL UNIQUE, 
    descripcion VARCHAR(150), 
    estado ENUM('Activo','Inactivo') NOT NULL DEFAULT 'Activo' 
) ENGINE=InnoDB; 

CREATE TABLE usuario ( 
    id_usuario INT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(60) NOT NULL, 
    apellido VARCHAR(60) NOT NULL, 
    documento VARCHAR(20) NOT NULL UNIQUE, 
    correo VARCHAR(100) NOT NULL UNIQUE, 
    telefono VARCHAR(20), 
    username VARCHAR(40) NOT NULL UNIQUE, 
    password_hash VARCHAR(255) NOT NULL, 
    estado ENUM('Activo','Inactivo') NOT NULL DEFAULT 'Activo', 
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    id_rol INT NOT NULL, 
    CONSTRAINT fk_usuario_rol 
        FOREIGN KEY (id_rol) REFERENCES rol(id_rol) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE cliente ( 
    id_cliente INT AUTO_INCREMENT PRIMARY KEY, 
    nombre VARCHAR(60) NOT NULL, 
    apellido VARCHAR(60) NOT NULL, 
    tipo_documento ENUM('CC','TI','CE','NIT','PASAPORTE','OTRO') NOT NULL, 
    numero_documento VARCHAR(20) NOT NULL UNIQUE, 
    correo VARCHAR(100), 
    telefono VARCHAR(20), 
    direccion VARCHAR(150), 
    estado_cuenta ENUM('Al día','Pendiente','Mora','Inactivo') NOT NULL DEFAULT 'Al día', 
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP 
) ENGINE=InnoDB; 

CREATE TABLE categoria ( 
    id_categoria INT AUTO_INCREMENT PRIMARY KEY, 
    nombre_categoria VARCHAR(80) NOT NULL UNIQUE, 
    descripcion VARCHAR(150), 
    estado ENUM('Activa','Inactiva') NOT NULL DEFAULT 'Activa' 
) ENGINE=InnoDB; 

CREATE TABLE proveedor ( 
    id_proveedor INT AUTO_INCREMENT PRIMARY KEY, 
    nombre_proveedor VARCHAR(100) NOT NULL, 
    nit VARCHAR(20) NOT NULL UNIQUE, 
    telefono VARCHAR(20), 
    correo VARCHAR(100), 
    direccion VARCHAR(150), 
    estado ENUM('Activo','Inactivo') NOT NULL DEFAULT 'Activo' 
) ENGINE=InnoDB; 

CREATE TABLE producto ( 
    id_producto INT AUTO_INCREMENT PRIMARY KEY, 
    codigo_producto VARCHAR(30) NOT NULL UNIQUE, 
    nombre_producto VARCHAR(100) NOT NULL, 
    descripcion VARCHAR(200), 
    precio_venta DECIMAL(12,2) NOT NULL, 
    stock INT NOT NULL DEFAULT 0, 
    unidad_medida VARCHAR(20) NOT NULL, 
    estado ENUM('Activo','Inactivo') NOT NULL DEFAULT 'Activo', 
    id_categoria INT NOT NULL, 
    id_proveedor INT NOT NULL, 
    CONSTRAINT chk_producto_precio CHECK (precio_venta >= 0), 
    CONSTRAINT chk_producto_stock CHECK (stock >= 0), 
    CONSTRAINT fk_producto_categoria 
        FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_producto_proveedor 
        FOREIGN KEY (id_proveedor) REFERENCES proveedor(id_proveedor) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE venta ( 
    id_venta INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_venta DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    subtotal DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    descuento DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    impuesto DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    total DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    estado_venta ENUM('Emitida','Anulada','Pendiente') NOT NULL DEFAULT 'Emitida', 
    id_cliente INT NOT NULL, 
    id_usuario INT NOT NULL, 
    CONSTRAINT chk_venta_subtotal CHECK (subtotal >= 0), 
    CONSTRAINT chk_venta_descuento CHECK (descuento >= 0), 
    CONSTRAINT chk_venta_impuesto CHECK (impuesto >= 0), 
    CONSTRAINT chk_venta_total CHECK (total >= 0), 
    CONSTRAINT fk_venta_cliente 
        FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_venta_usuario 
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE detalle_venta ( 
    id_detalle INT AUTO_INCREMENT PRIMARY KEY, 
    cantidad INT NOT NULL, 
    precio_unitario DECIMAL(12,2) NOT NULL, 
    descuento_item DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    subtotal_item DECIMAL(12,2) NOT NULL, 
    id_venta INT NOT NULL, 
    id_producto INT NOT NULL, 
    CONSTRAINT chk_detalle_cantidad CHECK (cantidad > 0), 
    CONSTRAINT chk_detalle_precio CHECK (precio_unitario >= 0), 
    CONSTRAINT chk_detalle_descuento CHECK (descuento_item >= 0), 
    CONSTRAINT chk_detalle_subtotal CHECK (subtotal_item >= 0), 
    CONSTRAINT uq_detalle_venta_producto UNIQUE (id_venta, id_producto), 
    CONSTRAINT fk_detalle_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE CASCADE, 
    CONSTRAINT fk_detalle_producto 
        FOREIGN KEY (id_producto) REFERENCES producto(id_producto) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE pago ( 
    id_pago INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_pago DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    metodo_pago ENUM('Efectivo','Nequi','Davivienda','Credito','Otro') NOT NULL, 
    monto DECIMAL(12,2) NOT NULL, 
    referencia VARCHAR(60), 
    estado_pago ENUM('Pendiente','Aprobado','Rechazado') NOT NULL DEFAULT 'Aprobado', 
    id_venta INT NOT NULL, 
    CONSTRAINT chk_pago_monto CHECK (monto > 0), 
    CONSTRAINT fk_pago_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE CASCADE 
) ENGINE=InnoDB; 

CREATE TABLE factura ( 
    id_factura INT AUTO_INCREMENT PRIMARY KEY, 
    numero_factura VARCHAR(30) NOT NULL UNIQUE, 
    fecha_emision DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    tipo_factura ENUM('Electronica','POS','NotaCredito') NOT NULL DEFAULT 'POS', 
    subtotal DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    impuesto DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    total DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    estado_factura ENUM('Autorizada','Anulada','Pendiente') NOT NULL DEFAULT 'Pendiente', 
    id_venta INT NOT NULL UNIQUE, 
    CONSTRAINT chk_factura_subtotal CHECK (subtotal >= 0), 
    CONSTRAINT chk_factura_impuesto CHECK (impuesto >= 0), 
    CONSTRAINT chk_factura_total CHECK (total >= 0), 
    CONSTRAINT fk_factura_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE movimiento_inventario ( 
    id_movimiento_inventario INT AUTO_INCREMENT PRIMARY KEY, 
    tipo_movimiento ENUM('Entrada','Salida','Ajuste','Devolucion') NOT NULL, 
    cantidad INT NOT NULL, 
    motivo VARCHAR(150), 
    fecha_movimiento DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    stock_anterior INT NOT NULL, 
    stock_nuevo INT NOT NULL, 
    id_producto INT NOT NULL, 
    id_venta INT NULL, 
    CONSTRAINT chk_mov_inv_cantidad CHECK (cantidad > 0), 
    CONSTRAINT chk_mov_inv_stock_ant CHECK (stock_anterior >= 0), 
    CONSTRAINT chk_mov_inv_stock_nuevo CHECK (stock_nuevo >= 0), 
    CONSTRAINT fk_mov_inv_producto 
        FOREIGN KEY (id_producto) REFERENCES producto(id_producto) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_mov_inv_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE SET NULL 
) ENGINE=InnoDB; 

CREATE TABLE caja ( 
    id_caja INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_apertura DATE NOT NULL, 
    hora_apertura TIME NOT NULL, 
    monto_inicial DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    fecha_cierre DATE NULL, 
    hora_cierre TIME NULL, 
    monto_final DECIMAL(12,2) NULL, 
    estado_caja ENUM('Abierta','Cerrada') NOT NULL DEFAULT 'Abierta', 
    id_usuario INT NOT NULL, 
    CONSTRAINT chk_caja_monto_inicial CHECK (monto_inicial >= 0), 
    CONSTRAINT chk_caja_monto_final CHECK (monto_final IS NULL OR monto_final >= 0), 
    CONSTRAINT fk_caja_usuario 
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE movimiento_caja ( 
    id_mov_caja INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_movimiento DATE NOT NULL, 
    hora_movimiento TIME NOT NULL, 
    tipo_movimiento ENUM('Ingreso','Egreso','Ajuste') NOT NULL, 
    concepto VARCHAR(150) NOT NULL, 
    monto DECIMAL(12,2) NOT NULL, 
    id_caja INT NOT NULL, 
    id_venta INT NULL, 
    id_usuario INT NOT NULL, 
    CONSTRAINT chk_mov_caja_monto CHECK (monto >= 0), 
    CONSTRAINT fk_mov_caja_caja 
        FOREIGN KEY (id_caja) REFERENCES caja(id_caja) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_mov_caja_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE SET NULL, 
    CONSTRAINT fk_mov_caja_usuario 
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE devolucion ( 
    id_devolucion INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_devolucion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    motivo VARCHAR(150) NOT NULL, 
    monto_devuelto DECIMAL(12,2) NOT NULL DEFAULT 0.00, 
    estado_devolucion ENUM('Solicitada','Aprobada','Rechazada','Procesada') NOT NULL DEFAULT 'Solicitada', 
    id_venta INT NOT NULL, 
    id_usuario INT NOT NULL, 
    CONSTRAINT chk_devolucion_monto CHECK (monto_devuelto >= 0), 
    CONSTRAINT fk_devolucion_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_devolucion_usuario 
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE TABLE abono ( 
    id_abono INT AUTO_INCREMENT PRIMARY KEY, 
    fecha_abono DATE NOT NULL, 
    monto_abono DECIMAL(12,2) NOT NULL, 
    metodo_pago ENUM('Efectivo','Nequi','Davivienda','Credito','Otro') NOT NULL, 
    observacion VARCHAR(150), 
    saldo_anterior DECIMAL(12,2) NOT NULL, 
    saldo_restante DECIMAL(12,2) NOT NULL, 
    id_cliente INT NOT NULL, 
    id_venta INT NOT NULL, 
    CONSTRAINT chk_abono_monto CHECK (monto_abono > 0), 
    CONSTRAINT chk_abono_saldo_anterior CHECK (saldo_anterior >= 0), 
    CONSTRAINT chk_abono_saldo_restante CHECK (saldo_restante >= 0), 
    CONSTRAINT fk_abono_cliente 
        FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT, 
    CONSTRAINT fk_abono_venta 
        FOREIGN KEY (id_venta) REFERENCES venta(id_venta) 
        ON UPDATE CASCADE 
        ON DELETE RESTRICT 
) ENGINE=InnoDB; 

CREATE INDEX idx_usuario_rol ON usuario(id_rol); 
CREATE INDEX idx_producto_categoria ON producto(id_categoria); 
CREATE INDEX idx_producto_proveedor ON producto(id_proveedor); 
CREATE INDEX idx_venta_cliente ON venta(id_cliente); 
CREATE INDEX idx_venta_usuario ON venta(id_usuario); 
CREATE INDEX idx_detalle_venta ON detalle_venta(id_venta); 
CREATE INDEX idx_detalle_producto ON detalle_venta(id_producto); 
CREATE INDEX idx_pago_venta ON pago(id_venta); 
CREATE INDEX idx_mov_inv_producto ON movimiento_inventario(id_producto); 
CREATE INDEX idx_mov_inv_venta ON movimiento_inventario(id_venta); 
CREATE INDEX idx_caja_usuario ON caja(id_usuario); 
CREATE INDEX idx_mov_caja_caja ON movimiento_caja(id_caja); 
CREATE INDEX idx_mov_caja_venta ON movimiento_caja(id_venta); 
CREATE INDEX idx_mov_caja_usuario ON movimiento_caja(id_usuario); 
CREATE INDEX idx_devolucion_venta ON devolucion(id_venta); 
CREATE INDEX idx_devolucion_usuario ON devolucion(id_usuario); 
CREATE INDEX idx_abono_cliente ON abono(id_cliente); 
CREATE INDEX idx_abono_venta ON abono(id_venta); 