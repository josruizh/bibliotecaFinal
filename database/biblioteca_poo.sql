-- Proyecto final de Programación Orientada a Objetos
-- Autor: José David Hernández Aranzales
-- Motor recomendado: MySQL 8.0 o superior

CREATE DATABASE IF NOT EXISTS biblioteca_poo
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE biblioteca_poo;

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(120) NOT NULL UNIQUE,
    telefono VARCHAR(20) NOT NULL,
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS material (
    id_material INT AUTO_INCREMENT PRIMARY KEY,
    tipo ENUM('LIBRO', 'REVISTA') NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(120) NOT NULL,
    anio_publicacion INT NOT NULL,
    existencias INT NOT NULL DEFAULT 0,
    codigo VARCHAR(30) NOT NULL UNIQUE COMMENT 'ISBN para libro o ISSN para revista',
    detalle VARCHAR(80) NOT NULL COMMENT 'Género para libro o edición para revista',
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_material_anio CHECK (anio_publicacion BETWEEN 1000 AND 2200),
    CONSTRAINT chk_material_existencias CHECK (existencias >= 0)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS prestamo (
    id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_material INT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_limite DATE NOT NULL,
    fecha_devolucion DATE NULL,
    estado ENUM('ACTIVO', 'DEVUELTO') NOT NULL DEFAULT 'ACTIVO',
    CONSTRAINT fk_prestamo_usuario
        FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_prestamo_material
        FOREIGN KEY (id_material) REFERENCES material(id_material)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    INDEX idx_prestamo_estado (estado),
    INDEX idx_prestamo_usuario_material (id_usuario, id_material)
) ENGINE = InnoDB;

-- Datos iniciales para probar inmediatamente el sistema.
INSERT IGNORE INTO usuario (id_usuario, nombre, correo, telefono) VALUES
    (1, 'Ana López', 'ana.lopez@correo.com', '4771234567'),
    (2, 'Carlos Ramírez', 'carlos.ramirez@correo.com', '4772345678'),
    (3, 'María Torres', 'maria.torres@correo.com', '4773456789');

INSERT IGNORE INTO material
    (id_material, tipo, titulo, autor, anio_publicacion, existencias, codigo, detalle)
VALUES
    (101, 'LIBRO', 'Cien años de soledad', 'Gabriel García Márquez', 1967, 2, '9780307474728', 'Novela'),
    (102, 'LIBRO', 'El principito', 'Antoine de Saint-Exupéry', 1943, 1, '9780156012195', 'Fábula'),
    (103, 'LIBRO', '1984', 'George Orwell', 1949, 2, '9780451524935', 'Distopía'),
    (104, 'REVISTA', 'National Geographic', 'National Geographic Society', 2026, 3, '0027-9358', 'Agosto 2026'),
    (105, 'REVISTA', 'Muy Interesante', 'Zinet Media', 2026, 2, '0188-3812', 'Número 08');

SELECT * FROM usuario;
SELECT * FROM material;
SELECT * FROM prestamo;
