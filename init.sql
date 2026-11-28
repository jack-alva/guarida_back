-- Script de inicializacion de la base de datos
-- Este archivo se ejecuta automaticamente cuando el contenedor MySQL se crea por primera vez

CREATE DATABASE IF NOT EXISTS repuestos_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE repuestos_db;

-- Las entidades JPA crean las tablas con nombres y columnas snake_case via ddl-auto=update.
-- fecha_registro, fecha_emision y fecha_pago tienen DEFAULT CURRENT_TIMESTAMP en sus entidades.
-- Este archivo puede usarse para datos iniciales de prueba despues de crear las tablas.

-- Categoria de ejemplo (comentadas, descomenta para usar)
-- INSERT INTO categoria (nombre, descripcion) VALUES ('Motor', 'Repuestos de motor');
-- INSERT INTO categoria (nombre, descripcion) VALUES ('Frenos', 'Sistema de frenos');
-- INSERT INTO categoria (nombre, descripcion) VALUES ('Suspensión', 'Sistema de suspensión');
-- INSERT INTO categoria (nombre, descripcion) VALUES ('Eléctrico', 'Sistema eléctrico');
-- INSERT INTO categoria (nombre, descripcion) VALUES ('Carrocería', 'Partes de carrocería');
