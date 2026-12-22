-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: aerolineadb
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `aeropuertos`
--

DROP TABLE IF EXISTS `aeropuertos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aeropuertos` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `ciudad` varchar(60) NOT NULL,
  `pais` varchar(60) NOT NULL,
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aeropuertos`
--

LOCK TABLES `aeropuertos` WRITE;
/*!40000 ALTER TABLE `aeropuertos` DISABLE KEYS */;
INSERT INTO `aeropuertos` VALUES ('BOG','Aeropuerto El Dorado','Bogotá','Colombia'),('CUE','Aeropuerto Mariscal Lamar','Cuenca','Ecuador'),('GPS','Aeropuerto Seymour','Galápagos','Ecuador'),('GYE','Aeropuerto José Joaquín de Olmedo','Guayaquil','Ecuador'),('LIM','Aeropuerto Jorge Chávez','Lima','Perú'),('MAD','Aeropuerto Adolfo Suárez Madrid-Barajas','Madrid','España'),('MIA','Aeropuerto Internacional de Miami','Miami','Estados Unidos'),('PTY','Aeropuerto Tocumen','Ciudad de Panamá','Panamá'),('SCL','Aeropuerto Arturo Merino Benítez','Santiago','Chile'),('UIO','Aeropuerto Mariscal Sucre','Quito','Ecuador');
/*!40000 ALTER TABLE `aeropuertos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `aviones`
--

DROP TABLE IF EXISTS `aviones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aviones` (
  `matricula` varchar(10) NOT NULL,
  `modelo` varchar(40) NOT NULL,
  `fabricante` varchar(40) NOT NULL,
  `capacidad` int NOT NULL,
  PRIMARY KEY (`matricula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aviones`
--

LOCK TABLES `aviones` WRITE;
/*!40000 ALTER TABLE `aviones` DISABLE KEYS */;
INSERT INTO `aviones` VALUES ('HC-AAA','A320','Airbus',180),('HC-AAB','A319','Airbus',144),('HC-BAA','737-800','Boeing',189),('HC-BAB','737-700','Boeing',140),('HC-CAA','E190','Embraer',100),('HC-CAB','E175','Embraer',78),('HC-DAA','ATR 72','ATR',70),('HC-EAA','A321','Airbus',220),('HC-FAA','787-8','Boeing',242),('HC-GAA','A330','Airbus',277);
/*!40000 ALTER TABLE `aviones` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `boletos`
--

DROP TABLE IF EXISTS `boletos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `boletos` (
  `codigo` varchar(10) NOT NULL,
  `cedula` char(10) NOT NULL,
  `vuelo` varchar(10) NOT NULL,
  `asiento` varchar(5) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `cedula` (`cedula`),
  KEY `vuelo` (`vuelo`),
  CONSTRAINT `boletos_ibfk_1` FOREIGN KEY (`cedula`) REFERENCES `pasajeros` (`cedula`),
  CONSTRAINT `boletos_ibfk_2` FOREIGN KEY (`vuelo`) REFERENCES `vuelos` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `boletos`
--

LOCK TABLES `boletos` WRITE;
/*!40000 ALTER TABLE `boletos` DISABLE KEYS */;
INSERT INTO `boletos` VALUES ('B001','1712345670','V001','10A',45.00),('B002','1723456781','V002','11B',82.50),('B003','0912345672','V003','12C',120.00),('B004','1104567893','V004','13D',157.50),('B005','1756789014','V005','14E',195.00),('B006','0102345675','V006','15F',232.50),('B007','1715678906','V007','16A',270.00),('B008','1809876547','V008','17B',307.50),('B009','1311234568','V009','18C',345.00),('B010','1722345679','V010','19D',382.50);
/*!40000 ALTER TABLE `boletos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pasajeros`
--

DROP TABLE IF EXISTS `pasajeros`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pasajeros` (
  `cedula` char(10) NOT NULL,
  `nombre` varchar(60) NOT NULL,
  `apellido` varchar(60) NOT NULL,
  `nacionalidad` varchar(40) NOT NULL,
  `telefono` char(10) NOT NULL,
  PRIMARY KEY (`cedula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pasajeros`
--

LOCK TABLES `pasajeros` WRITE;
/*!40000 ALTER TABLE `pasajeros` DISABLE KEYS */;
INSERT INTO `pasajeros` VALUES ('0102345675','Sofía','Vera','Ecuatoriana','0987654305'),('0912345672','Carlos','Mora','Ecuatoriana','0987654302'),('1104567893','Ana','Salazar','Ecuatoriana','0987654303'),('1311234568','Andrés','Torres','Ecuatoriana','0987654308'),('1712345670','Juan','Pérez','Ecuatoriana','0987654300'),('1715678906','Diego','Castro','Ecuatoriana','0987654306'),('1722345679','Valeria','Núñez','Ecuatoriana','0987654309'),('1723456781','María','Gómez','Ecuatoriana','0987654301'),('1756789014','Luis','Andrade','Ecuatoriana','0987654304'),('1809876547','Paola','Ramos','Ecuatoriana','0987654307');
/*!40000 ALTER TABLE `pasajeros` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vuelos`
--

DROP TABLE IF EXISTS `vuelos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vuelos` (
  `codigo` varchar(10) NOT NULL,
  `matricula` varchar(10) NOT NULL,
  `origen` varchar(10) NOT NULL,
  `destino` varchar(10) NOT NULL,
  `fecha` date NOT NULL,
  `hora` varchar(5) NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `matricula` (`matricula`),
  KEY `origen` (`origen`),
  KEY `destino` (`destino`),
  CONSTRAINT `vuelos_ibfk_1` FOREIGN KEY (`matricula`) REFERENCES `aviones` (`matricula`),
  CONSTRAINT `vuelos_ibfk_2` FOREIGN KEY (`origen`) REFERENCES `aeropuertos` (`codigo`),
  CONSTRAINT `vuelos_ibfk_3` FOREIGN KEY (`destino`) REFERENCES `aeropuertos` (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vuelos`
--

LOCK TABLES `vuelos` WRITE;
/*!40000 ALTER TABLE `vuelos` DISABLE KEYS */;
INSERT INTO `vuelos` VALUES ('V001','HC-AAA','UIO','GYE','2026-12-10','6:30'),('V002','HC-AAB','GYE','UIO','2026-12-11','7:30'),('V003','HC-BAA','UIO','CUE','2026-12-12','8:30'),('V004','HC-BAB','UIO','GPS','2026-12-13','9:30'),('V005','HC-CAA','UIO','BOG','2026-12-14','10:30'),('V006','HC-CAB','GYE','LIM','2026-12-15','11:30'),('V007','HC-DAA','UIO','PTY','2026-12-16','12:30'),('V008','HC-EAA','GYE','MIA','2026-12-17','13:30'),('V009','HC-FAA','UIO','MAD','2026-12-18','14:30'),('V010','HC-GAA','GYE','SCL','2026-12-19','15:30');
/*!40000 ALTER TABLE `vuelos` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-22  3:56:59
