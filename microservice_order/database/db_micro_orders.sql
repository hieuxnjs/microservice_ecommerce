-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_micro_orders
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
-- Table structure for table `order_items`
--

DROP TABLE IF EXISTS `order_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_items` (
  `id` varchar(36) NOT NULL,
  `order_id` varchar(36) NOT NULL,
  `product_id` varchar(36) NOT NULL,
  `product_name` varchar(150) NOT NULL,
  `price` decimal(15,2) NOT NULL,
  `quantity` int NOT NULL,
  `is_deleted` tinyint(1) NOT NULL DEFAULT '0',
  `created_date` datetime DEFAULT NULL,
  `created_by` varchar(255) DEFAULT NULL,
  `last_modified_date` datetime DEFAULT NULL,
  `last_modified_by` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_order_items_order` (`order_id`),
  CONSTRAINT `fk_order_order_item` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`),
  CONSTRAINT `chk_item_price` CHECK ((`price` >= 0)),
  CONSTRAINT `chk_item_qty` CHECK ((`quantity` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_items`
--

LOCK TABLES `order_items` WRITE;
/*!40000 ALTER TABLE `order_items` DISABLE KEYS */;
INSERT INTO `order_items` VALUES ('29815589-903b-4c92-84fb-8b8425f8cfd9','fd6c0451-7b39-4550-8279-1e41713bc0ca','prod-0001','iPhone 16 Pro Max',32990000.00,2,0,'2026-11-28 12:13:54','system','2026-11-28 12:13:54','system'),('329b92a3-be1e-4bca-bc5e-ff49196cc769','d9db9417-551c-4599-97bf-a075291c2993','product-002','Mouse Logitech',500000.00,1,0,'2026-11-27 21:23:08','system','2026-11-27 21:23:08','system'),('3967f3ed-0814-469c-a5d9-51697f82fc85','058d96c5-e3fc-482e-a801-2b2725a3d1c9','prod-0002','Samsung Galaxy S25 Ultra',29990000.00,2,0,'2026-11-29 04:29:57','system','2026-11-29 04:29:57','system'),('39caf691-e4c5-4279-9ff1-eb2cc995177d','d9db9417-551c-4599-97bf-a075291c2993','product-001','Laptop Dell Inspiron',15000000.00,2,0,'2026-11-27 21:23:08','system','2026-11-27 21:23:08','system'),('47e3acb3-1694-472b-ad67-59976fe48b0c','2d044a90-e5ed-4534-969a-50f5c9df97d1','prod-0002','Samsung Galaxy S25 Ultra',29990000.00,5,0,'2026-11-28 16:32:04','system','2026-11-28 16:32:04','system'),('6208d309-4f79-411c-9709-18780d82a85e','058d96c5-e3fc-482e-a801-2b2725a3d1c9','prod-0003','MacBook Pro M4',45990000.00,1,0,'2026-11-29 04:29:57','system','2026-11-29 04:29:57','system'),('6a78f91b-1c05-4e3c-bf41-53b3c3845ac6','d6aac197-b92c-4370-8a1c-4367f709890b','prod-0003','MacBook Pro M4',45990000.00,1,0,'2026-11-28 19:24:30','system','2026-11-28 19:24:30','system'),('9074a1c6-5360-4e7e-85b2-117712539617','b9c0fd29-4743-42ba-9efb-8afc6476414c','prod-0003','MacBook Pro M4',45990000.00,1,0,'2026-11-29 04:39:21','system','2026-11-29 04:39:21','system'),('9c0d0f7e-2c5e-4349-a576-20887bca79e9','b9c0fd29-4743-42ba-9efb-8afc6476414c','prod-0002','Samsung Galaxy S25 Ultra',29990000.00,1,0,'2026-11-29 04:39:21','system','2026-11-29 04:39:21','system'),('be81206d-02c8-4ef1-842b-14e7dd1d304b','d6aac197-b92c-4370-8a1c-4367f709890b','prod-0002','Samsung Galaxy S25 Ultra',29990000.00,2,0,'2026-11-28 19:24:30','system','2026-11-28 19:24:30','system'),('e8031cf3-011b-4961-8645-e454b6e3cf2b','fd6c0451-7b39-4550-8279-1e41713bc0ca','prod-0002','Samsung Galaxy S25 Ultra',29990000.00,1,0,'2026-11-28 12:13:54','system','2026-11-28 12:13:54','system'),('f2f44c07-0d01-4a0c-9d7c-8c649ba68081','96f924fd-9442-419e-aaf0-c941a546c2c5','prod-0007','Áo thun basic',200000.00,3,0,'2026-11-28 16:31:33','system','2026-11-28 16:31:33','system'),('fad95673-5406-49a0-9c37-716245bbe841','96f924fd-9442-419e-aaf0-c941a546c2c5','prod-0008','Quần jean',400000.00,1,0,'2026-11-28 16:31:33','system','2026-11-28 16:31:33','system');
/*!40000 ALTER TABLE `order_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` varchar(36) NOT NULL,
  `customer_id` varchar(36) NOT NULL,
  `status` varchar(20) NOT NULL,
  `total_amount` decimal(15,2) NOT NULL,
  `version` bigint NOT NULL DEFAULT '0',
  `is_deleted` tinyint(1) NOT NULL DEFAULT '0',
  `created_date` datetime DEFAULT NULL,
  `created_by` varchar(255) DEFAULT NULL,
  `last_modified_date` datetime DEFAULT NULL,
  `last_modified_by` varchar(255) DEFAULT NULL,
  `cancel_reason` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_orders_customer_status` (`customer_id`,`status`),
  CONSTRAINT `chk_orders_total` CHECK ((`total_amount` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES ('058d96c5-e3fc-482e-a801-2b2725a3d1c9','customer-006','CONFIRMED',105970000.00,1,0,'2026-11-29 04:29:57','system','2026-11-29 04:29:58','system',NULL),('2d044a90-e5ed-4534-969a-50f5c9df97d1','customer-002','PENDING',149950000.00,0,0,'2026-11-28 16:32:04','system','2026-11-28 16:32:04','system',NULL),('96f924fd-9442-419e-aaf0-c941a546c2c5','customer-001','PENDING',1000000.00,0,0,'2026-11-28 16:31:33','system','2026-11-28 16:31:33','system',NULL),('b9c0fd29-4743-42ba-9efb-8afc6476414c','customer-008','CONFIRMED',75980000.00,1,0,'2026-11-29 04:39:21','system','2026-11-29 04:39:21','system',NULL),('d6aac197-b92c-4370-8a1c-4367f709890b','customer-006','PENDING',105970000.00,0,0,'2026-11-28 19:24:30','system','2026-11-28 19:24:30','system',NULL),('d9db9417-551c-4599-97bf-a075291c2993','user-001','SHIPPING',30500000.00,3,0,'2026-11-27 21:23:08','system','2026-11-27 21:43:31','system',NULL),('fd6c0451-7b39-4550-8279-1e41713bc0ca','user-001','PENDING',95970000.00,0,0,'2026-11-28 12:13:54','system','2026-11-28 12:13:54','system',NULL);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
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

-- Dump completed on 2026-12-07 21:57:45
