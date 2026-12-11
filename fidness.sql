-- Proyecto FIDNESS
-- Universidad Fidelitas
-- Estudiante: Jose Antonio Segura Robles
-- Base de datos del proyecto final

CREATE DATABASE IF NOT EXISTS fidness
CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE fidness;

SET NAMES utf8mb4;

-- Tabla de usuarios

CREATE TABLE usuarios (
    id_usuario INT NOT NULL AUTO_INCREMENT,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    PRIMARY KEY (id_usuario)
) ENGINE=InnoDB;

-- Tabla de ejercicios

CREATE TABLE ejercicios (
    id_ejercicio INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    descripcion VARCHAR(500),
    instrucciones VARCHAR(500),
    PRIMARY KEY (id_ejercicio)
) ENGINE=InnoDB;

-- Tabla de rutinas

CREATE TABLE rutinas (
    id_rutina INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    id_usuario INT NOT NULL,
    PRIMARY KEY (id_rutina),
    FOREIGN KEY (id_usuario)
        REFERENCES usuarios(id_usuario)
) ENGINE=InnoDB;

-- Tabla de detalle de rutinas

CREATE TABLE detalle_rutina (
    id_detalle INT NOT NULL AUTO_INCREMENT,
    id_rutina INT NOT NULL,
    id_ejercicio INT NOT NULL,
    PRIMARY KEY (id_detalle),
    FOREIGN KEY (id_rutina)
        REFERENCES rutinas(id_rutina),
    FOREIGN KEY (id_ejercicio)
        REFERENCES ejercicios(id_ejercicio)
) ENGINE=InnoDB;



-- Usuario de prueba

INSERT INTO usuarios (usuario, contrasena)
VALUES ('jose123', SHA2('1234', 256));




-- Catalogo de ejercicios

INSERT INTO ejercicios
(nombre, categoria, descripcion, instrucciones)
VALUES
(
    'Sentadilla',
    'Pierna',
    'Ejercicio para fortalecer las piernas.',
    '1. Coloque los pies al ancho de los hombros.\n2. Flexione las rodillas y baje la cadera.\n3. Mantenga la espalda recta.\n4. Regrese lentamente a la posición inicial.'
),
(
    'Press de banca',
    'Pecho',
    'Ejercicio para fortalecer los músculos del pecho.',
    '1. Acuéstese sobre el banco con los pies apoyados.\n2. Sujete la barra con las manos separadas.\n3. Baje la barra de forma controlada hacia el pecho.\n4. Empuje la barra hasta extender los brazos.'
),
(
    'Jalón al pecho',
    'Espalda',
    'Ejercicio para fortalecer los músculos de la espalda.',
    '1. Siéntese frente a la máquina de polea alta.\n2. Sujete la barra con ambas manos.\n3. Lleve la barra hacia la parte superior del pecho.\n4. Regrese lentamente a la posición inicial.'
),
(
    'Elevaciones laterales',
    'Hombros',
    'Ejercicio para fortalecer los músculos de los hombros.',
    '1. Colóquese de pie con una mancuerna en cada mano.\n2. Mantenga los brazos ligeramente flexionados.\n3. Eleve los brazos hacia los lados hasta la altura de los hombros.\n4. Baje lentamente las mancuernas a la posición inicial.'
),
(
    'Curl de bíceps',
    'Bíceps',
    'Ejercicio para fortalecer los músculos del bíceps.',
    '1. Colóquese de pie con una mancuerna en cada mano.\n2. Mantenga los codos cerca del cuerpo.\n3. Flexione los brazos elevando las mancuernas.\n4. Baje lentamente hasta la posición inicial.'
),
(
    'Extensión de tríceps',
    'Tríceps',
    'Ejercicio para fortalecer los músculos del tríceps.',
    '1. Colóquese frente a una máquina de polea alta.\n2. Sujete la barra con ambas manos.\n3. Extienda los brazos hacia abajo manteniendo los codos cerca del cuerpo.\n4. Regrese lentamente a la posición inicial.'
);