-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_micro_products
-- ------------------------------------------------------
-- Server version	9.7.0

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
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'faed4092-4e31-11f1-b7dc-1c8549dc74b1:1-5726';

--
-- Table structure for table `categories`
--

DROP TABLE IF EXISTS `categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categories` (
  `id` varchar(36) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `parent_id` varchar(255) DEFAULT NULL,
  `is_deleted` tinyint(1) NOT NULL DEFAULT '0',
  `created_date` datetime DEFAULT NULL,
  `created_by` varchar(255) DEFAULT NULL,
  `last_modified_date` datetime DEFAULT NULL,
  `last_modified_by` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories`
--

LOCK TABLES `categories` WRITE;
/*!40000 ALTER TABLE `categories` DISABLE KEYS */;
INSERT INTO `categories` VALUES ('572b7459-79b5-4994-8955-6f6f0ab76c43','Máy vi tính','dfb2efff-5946-4bd9-906c-14545240fc00',0,'2026-11-27 19:13:59','system','2026-11-27 19:13:59','system'),('cat-0001','Điện thoại',NULL,0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('cat-0002','Laptop','dfb2efff-5946-4bd9-906c-14545240fc00',0,'2026-11-27 20:14:39','admin','2026-11-27 19:36:35','system'),('cat-0003','Phụ kiện',NULL,0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('cat-0004','Điện thoại Android','cat-0001',0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('cat-0005','Thời trang nam',NULL,0,'2026-11-28 23:20:38','system','2026-11-28 23:20:38','system'),('cat-0006','Giày dép',NULL,0,'2026-11-28 23:20:38','system','2026-11-28 23:20:38','system'),('dfb2efff-5946-4bd9-906c-14545240fc00','Thiết bị điện tử',NULL,0,'2026-11-27 19:12:02','system','2026-11-27 19:12:02','system');
/*!40000 ALTER TABLE `categories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `id` varchar(255) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `price` decimal(15,2) NOT NULL,
  `quantity_stock` int DEFAULT NULL,
  `category_id` varchar(36) DEFAULT NULL,
  `is_deleted` tinyint(1) NOT NULL DEFAULT '0',
  `created_date` datetime DEFAULT NULL,
  `created_by` varchar(255) DEFAULT NULL,
  `last_modified_date` datetime DEFAULT NULL,
  `last_modified_by` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `category_id` (`category_id`),
  CONSTRAINT `fk_category_product` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES ('c4ca13aa-5af5-4ae6-9b4b-c5293fc2fc33','iPhone 17 Pro Max',35000000.00,50,'cat-0001',0,'2026-11-27 13:16:37','system','2026-11-27 13:16:37','system'),('f855c803-5a2b-45db-a47c-9577f9d7ffcd','iPhone 17 Pro Max',34990000.00,50,'dfb2efff-5946-4bd9-906c-14545240fc00',0,'2026-11-27 19:43:15','system','2026-11-27 19:43:15','system'),('prod-0001','iPhone 16 Pro Max',32990000.00,47,'cat-0001',0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('prod-0002','Samsung Galaxy S25 Ultra',29990000.00,22,'cat-0004',0,'2026-11-27 20:14:39','admin','2026-11-29 04:39:21','admin'),('prod-0003','MacBook Pro M4',45990000.00,16,'cat-0002',0,'2026-11-27 20:14:39','admin','2026-11-29 04:39:21','admin'),('prod-0004','Dell XPS 15',38990000.00,15,'cat-0002',0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('prod-0005','Tai nghe AirPods Pro 2',5990000.00,100,'cat-0003',0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('prod-0006','Sạc nhanh 65W',450000.00,200,'cat-0003',0,'2026-11-27 20:14:39','admin','2026-11-27 20:14:39','admin'),('prod-0007','Áo thun basic',200000.00,7,'cat-0001',0,'2026-11-28 23:20:38','system','2026-11-28 23:20:38','system'),('prod-0008','Quần jean',400000.00,1,'cat-0001',0,'2026-11-28 23:20:38','system','2026-11-28 23:20:38','system'),('prod-0009','Giày sneaker',800000.00,0,'cat-0002',0,'2026-11-28 23:20:38','system','2026-11-28 23:20:38','system');
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-07 21:58:35
