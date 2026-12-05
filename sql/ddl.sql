-- =====================================================================
-- Proyecto Integrador: Sistema de inventario y ventas de una tienda
-- Script DDL (Definición de Datos), esquema normalizado en 3FN
-- Universidad Autónoma de Yucatán, Facultad de Matemáticas
-- Asignatura: Diseño de Bases de Datos
-- Equipo 2: David Enrique García Torres, Jorge Eduardo Ku May
-- Motor: MySQL 8.0 (los CHECK requieren 8.0.16 o superior)
-- =====================================================================

CREATE DATABASE IF NOT EXISTS tienda_inventario
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE tienda_inventario;

-- ---------------------------------------------------------------------
-- NIVEL 1: tablas independientes (no tienen llaves foráneas)
-- ---------------------------------------------------------------------

-- Categoría: departamento al que pertenece cada producto
CREATE TABLE IF NOT EXISTS categoria (
  id_categoria INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(50)  NOT NULL UNIQUE,
  descripcion  VARCHAR(200)
) ENGINE=InnoDB;

-- Proveedor: empresas que surten la mercancía
CREATE TABLE IF NOT EXISTS proveedor (
  id_proveedor INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100) NOT NULL,
  telefono     VARCHAR(15),
  correo       VARCHAR(100)
) ENGINE=InnoDB;

-- Rol: permisos o puesto que desempeña un empleado
CREATE TABLE IF NOT EXISTS rol (
  id_rol INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(30) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- NIVEL 2: dependen solo de tablas del nivel 1
-- ---------------------------------------------------------------------

-- Empleado: quien opera el sistema (FK -> rol)
CREATE TABLE IF NOT EXISTS empleado (
  id_empleado INT AUTO_INCREMENT PRIMARY KEY,
  nombre      VARCHAR(50) NOT NULL,
  apellido    VARCHAR(50) NOT NULL,
  id_rol      INT NOT NULL,
  CONSTRAINT fk_empleado_rol
    FOREIGN KEY (id_rol) REFERENCES rol(id_rol)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- Producto: artículos a la venta (FK -> categoria)
CREATE TABLE IF NOT EXISTS producto (
  id_producto  INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(100)  NOT NULL,
  precio       DECIMAL(10,2) NOT NULL CHECK (precio > 0),
  existencias  INT NOT NULL DEFAULT 0 CHECK (existencias >= 0),
  stock_minimo INT NOT NULL DEFAULT 0 CHECK (stock_minimo >= 0),
  id_categoria INT NOT NULL,
  CONSTRAINT fk_producto_categoria
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- NIVEL 3: dependen de tablas del nivel 2 (y del nivel 1)
-- ---------------------------------------------------------------------

-- Compra: entrada de inventario (FK -> proveedor, empleado)
CREATE TABLE IF NOT EXISTS compra (
  id_compra    INT AUTO_INCREMENT PRIMARY KEY,
  fecha        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  id_proveedor INT NOT NULL,
  id_empleado  INT NOT NULL,
  CONSTRAINT fk_compra_proveedor
    FOREIGN KEY (id_proveedor) REFERENCES proveedor(id_proveedor)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_compra_empleado
    FOREIGN KEY (id_empleado) REFERENCES empleado(id_empleado)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- Venta: venta realizada en caja (FK -> empleado)
CREATE TABLE IF NOT EXISTS venta (
  id_venta    INT AUTO_INCREMENT PRIMARY KEY,
  fecha       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  id_empleado INT NOT NULL,
  CONSTRAINT fk_venta_empleado
    FOREIGN KEY (id_empleado) REFERENCES empleado(id_empleado)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- NIVEL 4: tablas de detalle (resuelven las relaciones N:M)
-- Llave primaria compuesta: un producto aparece una sola vez por
-- compra o por venta.
-- ---------------------------------------------------------------------

-- DetalleCompra: productos de cada compra, con su costo al momento
CREATE TABLE IF NOT EXISTS detalle_compra (
  id_compra      INT NOT NULL,
  id_producto    INT NOT NULL,
  cantidad       INT NOT NULL CHECK (cantidad > 0),
  costo_unitario DECIMAL(10,2) NOT NULL CHECK (costo_unitario > 0),
  PRIMARY KEY (id_compra, id_producto),
  CONSTRAINT fk_detcompra_compra
    FOREIGN KEY (id_compra) REFERENCES compra(id_compra)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_detcompra_producto
    FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- DetalleVenta: productos de cada venta, con el precio al momento
CREATE TABLE IF NOT EXISTS detalle_venta (
  id_venta        INT NOT NULL,
  id_producto     INT NOT NULL,
  cantidad        INT NOT NULL CHECK (cantidad > 0),
  precio_unitario DECIMAL(10,2) NOT NULL CHECK (precio_unitario > 0),
  PRIMARY KEY (id_venta, id_producto),
  CONSTRAINT fk_detventa_venta
    FOREIGN KEY (id_venta) REFERENCES venta(id_venta)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_detventa_producto
    FOREIGN KEY (id_producto) REFERENCES producto(id_producto)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- Verificación
SHOW TABLES;