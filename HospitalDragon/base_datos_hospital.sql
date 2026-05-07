CREATE DATABASE IF NOT EXISTS hospital_dragon;
USE hospital_dragon;

CREATE TABLE tbl_pacientes (
    id_expediente INT PRIMARY KEY AUTO_INCREMENT,
    nombre_paciente VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    peso DECIMAL(5,2),
    talla DECIMAL(5,2),
    tipo_sangre VARCHAR(5),
    alergias TEXT
);

CREATE TABLE tbl_recetas (
    folio_receta INT PRIMARY KEY AUTO_INCREMENT,
    id_expediente INT NOT NULL,
    matricula_medico VARCHAR(50) NOT NULL,
    indicaciones TEXT NOT NULL,
    fecha_emision DATE NOT NULL,
    FOREIGN KEY (id_expediente) REFERENCES tbl_pacientes(id_expediente) ON DELETE CASCADE
);

-- REGISTROS DE PRUEBA
INSERT INTO tbl_pacientes (nombre_paciente, edad, peso, talla, tipo_sangre, alergias) 
VALUES ('Roberto Silva', 50, 79.5, 1.78, 'AB+', 'Ninguna');

INSERT INTO tbl_pacientes (nombre_paciente, edad, peso, talla, tipo_sangre, alergias) 
VALUES ('Lucia Gomez', 34, 65.0, 1.60, 'O+', 'Penicilina');

INSERT INTO tbl_recetas (id_expediente, matricula_medico, indicaciones, fecha_emision)
VALUES (1, 'MED-001', 'Tomar Paracetamol cada 8 horas.', '2026-05-07');