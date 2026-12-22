SET NAMES utf8mb4;

CREATE TABLE aeropuertos (
    codigo VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    ciudad VARCHAR(60) NOT NULL,
    pais VARCHAR(60) NOT NULL
);

INSERT INTO aeropuertos (codigo, nombre, ciudad, pais) VALUES
    ('UIO', 'Aeropuerto Mariscal Sucre', 'Quito', 'Ecuador'),
    ('GYE', 'Aeropuerto José Joaquín de Olmedo', 'Guayaquil', 'Ecuador'),
    ('CUE', 'Aeropuerto Mariscal Lamar', 'Cuenca', 'Ecuador'),
    ('GPS', 'Aeropuerto Seymour', 'Galápagos', 'Ecuador'),
    ('BOG', 'Aeropuerto El Dorado', 'Bogotá', 'Colombia'),
    ('LIM', 'Aeropuerto Jorge Chávez', 'Lima', 'Perú'),
    ('PTY', 'Aeropuerto Tocumen', 'Ciudad de Panamá', 'Panamá'),
    ('MIA', 'Aeropuerto Internacional de Miami', 'Miami', 'Estados Unidos'),
    ('MAD', 'Aeropuerto Adolfo Suárez Madrid-Barajas', 'Madrid', 'España'),
    ('SCL', 'Aeropuerto Arturo Merino Benítez', 'Santiago', 'Chile');

CREATE TABLE aviones (
    matricula VARCHAR(10) PRIMARY KEY,
    modelo VARCHAR(40) NOT NULL,
    fabricante VARCHAR(40) NOT NULL,
    capacidad INT NOT NULL
);

INSERT INTO aviones (matricula, modelo, fabricante, capacidad) VALUES
    ('HC-AAA', 'A320', 'Airbus', 180),
    ('HC-AAB', 'A319', 'Airbus', 144),
    ('HC-BAA', '737-800', 'Boeing', 189),
    ('HC-BAB', '737-700', 'Boeing', 140),
    ('HC-CAA', 'E190', 'Embraer', 100),
    ('HC-CAB', 'E175', 'Embraer', 78),
    ('HC-DAA', 'ATR 72', 'ATR', 70),
    ('HC-EAA', 'A321', 'Airbus', 220),
    ('HC-FAA', '787-8', 'Boeing', 242),
    ('HC-GAA', 'A330', 'Airbus', 277);

CREATE TABLE pasajeros (
    cedula CHAR(10) PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    apellido VARCHAR(60) NOT NULL,
    nacionalidad VARCHAR(40) NOT NULL,
    telefono CHAR(10) NOT NULL
);

INSERT INTO pasajeros (cedula, nombre, apellido, nacionalidad, telefono) VALUES
    ('1712345670', 'Juan', 'Pérez', 'Ecuatoriana', '0987654300'),
    ('1723456781', 'María', 'Gómez', 'Ecuatoriana', '0987654301'),
    ('0912345672', 'Carlos', 'Mora', 'Ecuatoriana', '0987654302'),
    ('1104567893', 'Ana', 'Salazar', 'Ecuatoriana', '0987654303'),
    ('1756789014', 'Luis', 'Andrade', 'Ecuatoriana', '0987654304'),
    ('0102345675', 'Sofía', 'Vera', 'Ecuatoriana', '0987654305'),
    ('1715678906', 'Diego', 'Castro', 'Ecuatoriana', '0987654306'),
    ('1809876547', 'Paola', 'Ramos', 'Ecuatoriana', '0987654307'),
    ('1311234568', 'Andrés', 'Torres', 'Ecuatoriana', '0987654308'),
    ('1722345679', 'Valeria', 'Núñez', 'Ecuatoriana', '0987654309');

CREATE TABLE vuelos (
    codigo VARCHAR(10) PRIMARY KEY,
    matricula VARCHAR(10) NOT NULL,
    origen VARCHAR(10) NOT NULL,
    destino VARCHAR(10) NOT NULL,
    fecha DATE NOT NULL,
    hora VARCHAR(5) NOT NULL,
    FOREIGN KEY (matricula) REFERENCES aviones(matricula),
    FOREIGN KEY (origen) REFERENCES aeropuertos(codigo),
    FOREIGN KEY (destino) REFERENCES aeropuertos(codigo)
);

INSERT INTO vuelos (codigo, matricula, origen, destino, fecha, hora) VALUES
    ('V001', 'HC-AAA', 'UIO', 'GYE', '2026-12-10', '6:30'),
    ('V002', 'HC-AAB', 'GYE', 'UIO', '2026-12-11', '7:30'),
    ('V003', 'HC-BAA', 'UIO', 'CUE', '2026-12-12', '8:30'),
    ('V004', 'HC-BAB', 'UIO', 'GPS', '2026-12-13', '9:30'),
    ('V005', 'HC-CAA', 'UIO', 'BOG', '2026-12-14', '10:30'),
    ('V006', 'HC-CAB', 'GYE', 'LIM', '2026-12-15', '11:30'),
    ('V007', 'HC-DAA', 'UIO', 'PTY', '2026-12-16', '12:30'),
    ('V008', 'HC-EAA', 'GYE', 'MIA', '2026-12-17', '13:30'),
    ('V009', 'HC-FAA', 'UIO', 'MAD', '2026-12-18', '14:30'),
    ('V010', 'HC-GAA', 'GYE', 'SCL', '2026-12-19', '15:30');

CREATE TABLE boletos (
    codigo VARCHAR(10) PRIMARY KEY,
    cedula CHAR(10) NOT NULL,
    vuelo VARCHAR(10) NOT NULL,
    asiento VARCHAR(5) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (cedula) REFERENCES pasajeros(cedula),
    FOREIGN KEY (vuelo) REFERENCES vuelos(codigo)
);

INSERT INTO boletos (codigo, cedula, vuelo, asiento, precio) VALUES
    ('B001', '1712345670', 'V001', '10A', 45.0),
    ('B002', '1723456781', 'V002', '11B', 82.5),
    ('B003', '0912345672', 'V003', '12C', 120.0),
    ('B004', '1104567893', 'V004', '13D', 157.5),
    ('B005', '1756789014', 'V005', '14E', 195.0),
    ('B006', '0102345675', 'V006', '15F', 232.5),
    ('B007', '1715678906', 'V007', '16A', 270.0),
    ('B008', '1809876547', 'V008', '17B', 307.5),
    ('B009', '1311234568', 'V009', '18C', 345.0),
    ('B010', '1722345679', 'V010', '19D', 382.5);
