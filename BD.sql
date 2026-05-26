CREATE DATABASE  IF NOT EXISTS `sistema_academico_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `sistema_academico_db`;
-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: sistema_academico_db
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `curso`
--

DROP TABLE IF EXISTS `curso`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `curso` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `descripcion` varchar(255) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `profesor_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKaxjbau3eh25smetxx7p9fy59b` (`profesor_id`),
  CONSTRAINT `FKaxjbau3eh25smetxx7p9fy59b` FOREIGN KEY (`profesor_id`) REFERENCES `usuario` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `curso`
--

LOCK TABLES `curso` WRITE;
/*!40000 ALTER TABLE `curso` DISABLE KEYS */;
INSERT INTO `curso` VALUES (1,'Curso de programación web con backend y frontend','Desarrollo Web',2),(2,'aprende ventas','Marketing',2);
/*!40000 ALTER TABLE `curso` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `matricula`
--

DROP TABLE IF EXISTS `matricula`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `matricula` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `asistencias` int DEFAULT NULL,
  `faltas` int DEFAULT NULL,
  `nota1` double DEFAULT NULL,
  `nota2` double DEFAULT NULL,
  `nota3` double DEFAULT NULL,
  `promedio` double DEFAULT NULL,
  `alumno_id` bigint DEFAULT NULL,
  `curso_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKg17c74dgy8mmfjn1fefoqmcuu` (`alumno_id`),
  KEY `FK133qjgbs681xntmnvxvg2g08w` (`curso_id`),
  CONSTRAINT `FK133qjgbs681xntmnvxvg2g08w` FOREIGN KEY (`curso_id`) REFERENCES `curso` (`id`),
  CONSTRAINT `FKg17c74dgy8mmfjn1fefoqmcuu` FOREIGN KEY (`alumno_id`) REFERENCES `usuario` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `matricula`
--

LOCK TABLES `matricula` WRITE;
/*!40000 ALTER TABLE `matricula` DISABLE KEYS */;
INSERT INTO `matricula` VALUES (1,8,2,15,16,17,16,3,1),(2,8,3,10,5,10,8.333333333333334,4,2),(3,8,0,11,13,15,13,4,1);
/*!40000 ALTER TABLE `matricula` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `direccion` varchar(255) DEFAULT NULL,
  `foto_nombre` varchar(255) DEFAULT NULL,
  `foto_url` varchar(255) DEFAULT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `rol` enum('ROLE_ADMIN','ROLE_ALUMNO','ROLE_PROFESOR') DEFAULT NULL,
  `telefono` varchar(255) DEFAULT NULL,
  `username` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK863n1y3x0jalatoir4325ehal` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Av. Principal 123','2ff537ac-a530-4992-8f3b-381dc96663ba_HD-wallpaper-anime-jujutsu-kaisen-satoru-gojo.jpg','/uploads/2ff537ac-a530-4992-8f3b-381dc96663ba_HD-wallpaper-anime-jujutsu-kaisen-satoru-gojo.jpg','Administrador','$2a$10$0mWwAwp6oAMy2fuNOEoW.udE1ODh263.9ydvRbf0xexsbrllvs1Qu','ROLE_ADMIN','999111222','admin'),(2,'Av. Docente 456','898af4af-5600-4f8f-933c-2b3d8cf53656_440762824_7485252324922383_2269838445465428618_n.jpg','/uploads/898af4af-5600-4f8f-933c-2b3d8cf53656_440762824_7485252324922383_2269838445465428618_n.jpg','Profesor Demo','$2a$10$VjSE2fo/QxThkXmdavPCquIsToeqkAHjB5yqYQlr4JPomR3ZOu8KK','ROLE_PROFESOR','999333444','profesor'),(3,'Av. Estudiante 789',NULL,NULL,'Alumno Demo','$2a$10$t1dSlTWyq4ApWgZcfhuzre/Bg32jiuCs.6Yod8ReGIhhmJLRvOyBO','ROLE_ALUMNO','999555666','alumno'),(4,'direccion ejemplo','9828acca-7bb5-43b4-bd1a-bfa666ba2128_fondo.png','/uploads/9828acca-7bb5-43b4-bd1a-bfa666ba2128_fondo.png','carlos','$2a$10$vlktADOuNp2SD2SfTqLtHedeBHTaIE1H1xXIA4Ey14HKYFFc.W/Ya','ROLE_ALUMNO','999111222','carlos41');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-26  2:34:40
