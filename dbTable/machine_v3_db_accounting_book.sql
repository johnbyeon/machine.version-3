CREATE DATABASE  IF NOT EXISTS `machine_v3_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `machine_v3_db`;
-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: machine_v3_db
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `accounting_book`
--

DROP TABLE IF EXISTS `accounting_book`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `accounting_book` (
  `acnt_num` int NOT NULL AUTO_INCREMENT,
  `acnt_cus_num` int NOT NULL,
  `acnt_pay_num` int NOT NULL,
  `acnt_product_num` int NOT NULL,
  `acnt_product_count` int NOT NULL DEFAULT '1',
  PRIMARY KEY (`acnt_num`),
  KEY `cus num` (`acnt_cus_num`),
  KEY `pay num` (`acnt_pay_num`),
  KEY `product num` (`acnt_product_num`),
  CONSTRAINT `cus num` FOREIGN KEY (`acnt_cus_num`) REFERENCES `user` (`cus_num`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `pay num` FOREIGN KEY (`acnt_pay_num`) REFERENCES `payment_history` (`pay_num`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `product num` FOREIGN KEY (`acnt_product_num`) REFERENCES `product` (`product_num`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `accounting_book`
--

LOCK TABLES `accounting_book` WRITE;
/*!40000 ALTER TABLE `accounting_book` DISABLE KEYS */;
INSERT INTO `accounting_book` VALUES (4,2,3,5,5),(5,2,4,3,3),(6,2,5,2,2),(7,2,6,7,7);
/*!40000 ALTER TABLE `accounting_book` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-07-28 12:32:23
