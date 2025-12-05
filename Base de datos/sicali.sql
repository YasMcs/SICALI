CREATE DATABASE IF NOT EXISTS sicali;
USE sicali;

-- ================================
-- TABLA CICLO
-- ================================
CREATE TABLE CICLO (
    id_ciclo INT PRIMARY KEY AUTO_INCREMENT,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL
);

-- ================================
-- TABLA PERIODO
-- ================================
CREATE TABLE PERIODO (
    id_periodo INT PRIMARY KEY AUTO_INCREMENT,
    id_ciclo INT NOT NULL,
    FOREIGN KEY (id_ciclo) REFERENCES CICLO(id_ciclo)
);

-- ================================
-- TABLA ASIGNATURA
-- ================================
CREATE TABLE ASIGNATURA (
    id_asignatura INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    codigo VARCHAR(50),
    descripcion VARCHAR(255)
);

-- ================================
-- TABLA USUARIO
-- ================================
CREATE TABLE USUARIO (
    id_usuario INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    ape_p VARCHAR(100) NOT NULL,
    ape_m VARCHAR(100),
    curp VARCHAR(20) UNIQUE,
    rfc VARCHAR(20),
    sexo VARCHAR(10),
    usuario VARCHAR(50) UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(50),
    habilitado BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ================================
-- TABLA GRUPO
-- ================================
CREATE TABLE GRUPO (
    id_grupo INT PRIMARY KEY AUTO_INCREMENT,
    grupo VARCHAR(50) NOT NULL,
    grado INT NOT NULL,
    id_periodo INT NOT NULL,
    id_docente INT NOT NULL,

    FOREIGN KEY (id_periodo) REFERENCES PERIODO(id_periodo),
    FOREIGN KEY (id_docente) REFERENCES USUARIO(id_usuario)
);

-- ================================
-- TABLA GRUPO_ASIGNATURA
-- ================================
CREATE TABLE GRUPO_ASIGNATURA (
    id_grupoAsignatura INT PRIMARY KEY AUTO_INCREMENT,
    id_grupo INT NOT NULL,
    id_asignatura INT NOT NULL,

    FOREIGN KEY (id_grupo) REFERENCES GRUPO(id_grupo),
    FOREIGN KEY (id_asignatura) REFERENCES ASIGNATURA(id_asignatura)
);

-- ================================
-- TABLA ESTUDIANTE_GRUPO
-- ================================
CREATE TABLE ESTUDIANTE_GRUPO (
    id_grupoAsignatura INT NOT NULL,
    id_estudiante INT NOT NULL,
    calificacion INT,

    PRIMARY KEY (id_grupoAsignatura, id_estudiante),

    FOREIGN KEY (id_grupoAsignatura) REFERENCES GRUPO_ASIGNATURA(id_grupoAsignatura),
    FOREIGN KEY (id_estudiante) REFERENCES USUARIO(id_usuario)
);

-- ================================
-- TABLA ASISTENCIA
-- ================================
CREATE TABLE ASISTENCIA (
    id_asistencia INT PRIMARY KEY AUTO_INCREMENT,
    id_estudiante INT NOT NULL,
    fecha DATE NOT NULL,
    id_grupo INT NOT NULL,
    asistencia BOOLEAN NOT NULL,

    FOREIGN KEY (id_estudiante) REFERENCES USUARIO(id_usuario),
    FOREIGN KEY (id_grupo) REFERENCES GRUPO(id_grupo),

    UNIQUE (id_estudiante, fecha)  -- Una asistencia por estudiante por día
);

-- ================================
-- TUTOR - ESTUDIANTE
-- ================================
CREATE TABLE TUTOR_ESTUDIANTE (
    id_tutor INT NOT NULL,
    id_estudiante INT NOT NULL,

    PRIMARY KEY (id_tutor, id_estudiante),

    FOREIGN KEY (id_tutor) REFERENCES USUARIO(id_usuario),
    FOREIGN KEY (id_estudiante) REFERENCES USUARIO(id_usuario)
);
