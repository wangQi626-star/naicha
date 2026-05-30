-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: springboot33h8r95p8
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `springboot33h8r95p8`
--

/*!40000 DROP DATABASE IF EXISTS `springboot33h8r95p8`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `springboot33h8r95p8` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `springboot33h8r95p8`;

--
-- Table structure for table `address`
--

DROP TABLE IF EXISTS `address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `address` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `address` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '地址',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '收货人',
  `phone` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '电话',
  `isdefault` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '是否默认地址[是/否]',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='地址';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `address`
--

LOCK TABLES `address` WRITE;
/*!40000 ALTER TABLE `address` DISABLE KEYS */;
INSERT INTO `address` VALUES (1,'2026-03-31 11:03:15',11,'宇宙银河系金星1号','金某','13823888881','是'),(2,'2026-03-31 11:03:15',12,'宇宙银河系木星1号','木某','13823888882','是'),(3,'2026-03-31 11:03:15',13,'宇宙银河系水星1号','水某','13823888883','是'),(4,'2026-03-31 11:03:15',14,'宇宙银河系火星1号','火某','13823888884','是'),(5,'2026-03-31 11:03:15',15,'宇宙银河系土星1号','土某','13823888885','是'),(6,'2026-03-31 11:03:15',16,'宇宙银河系月球1号','月某','13823888886','是'),(7,'2026-03-31 11:03:15',17,'宇宙银河系黑洞1号','黑某','13823888887','是'),(8,'2026-03-31 11:03:15',18,'宇宙银河系地球1号','地某','13823888888','是'),(9,'2026-03-31 11:11:44',1774955463618,'江苏省-无锡市-市辖区-测试','222','13614714714','是');
/*!40000 ALTER TABLE `address` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cart`
--

DROP TABLE IF EXISTS `cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `cart` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT 'naichashangcheng' COMMENT '商品表名',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `goodid` bigint(20) NOT NULL COMMENT '商品id',
  `goodname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `buynumber` int(11) NOT NULL COMMENT '购买数量',
  `price` double DEFAULT NULL COMMENT '单价',
  `yuangonggonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商户名称',
  `goodtype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '类型',
  PRIMARY KEY (`id`),
  KEY `price` (`price`),
  CONSTRAINT `cart_ibfk_1` FOREIGN KEY (`price`) REFERENCES `naichashangcheng` (`price`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购物车表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cart`
--

LOCK TABLES `cart` WRITE;
/*!40000 ALTER TABLE `cart` DISABLE KEYS */;
INSERT INTO `cart` VALUES (4,'2026-03-31 11:12:59','naichashangcheng',1774955463618,4,'芋圆烧仙草','upload/naichashangcheng_芋圆烧仙草1.jpg',2,99.9,'105','烧仙草'),(5,'2026-03-31 11:14:18','naichashangcheng',0,9,'珍珠奶茶','upload/1774955341572_806.jpg',2,16,'111','经典奶茶'),(6,'2026-03-31 11:14:28','naichashangcheng',1774955463618,9,'珍珠奶茶','upload/1774955341572_806.jpg',2,16,'111','经典奶茶');
/*!40000 ALTER TABLE `cart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chargerecord`
--

DROP TABLE IF EXISTS `chargerecord`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chargerecord` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色',
  `amount` double NOT NULL COMMENT '金额',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='充值记录表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chargerecord`
--

LOCK TABLES `chargerecord` WRITE;
/*!40000 ALTER TABLE `chargerecord` DISABLE KEYS */;
INSERT INTO `chargerecord` VALUES (1,'2026-03-31 11:03:15',1,'用户名1','角色1',1),(2,'2026-03-31 11:03:15',2,'用户名2','角色2',2),(3,'2026-03-31 11:03:15',3,'用户名3','角色3',3),(4,'2026-03-31 11:03:15',4,'用户名4','角色4',4),(5,'2026-03-31 11:03:15',5,'用户名5','角色5',5),(6,'2026-03-31 11:03:15',6,'用户名6','角色6',6),(7,'2026-03-31 11:03:15',7,'用户名7','角色7',7),(8,'2026-03-31 11:03:15',8,'用户名8','角色8',8),(9,'2026-03-31 11:11:54',1774955463618,'222','用户',213213);
/*!40000 ALTER TABLE `chargerecord` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chukuwuliao`
--

DROP TABLE IF EXISTS `chukuwuliao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chukuwuliao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `wuliaobianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料编号',
  `wuliaomingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料名称',
  `wuliaofenlei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料分类',
  `gongyingshang` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '供应商',
  `shuliang` int(11) DEFAULT NULL COMMENT '数量',
  `shoujia` double DEFAULT NULL COMMENT '售价',
  `zongjinrong` double DEFAULT NULL COMMENT '总金融',
  `chukushijian` datetime DEFAULT NULL COMMENT '出库时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='出库物料';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chukuwuliao`
--

LOCK TABLES `chukuwuliao` WRITE;
/*!40000 ALTER TABLE `chukuwuliao` DISABLE KEYS */;
INSERT INTO `chukuwuliao` VALUES (1,'2026-03-31 11:03:14','物料编号1','珍珠粉圆','加料原料','台湾风味食品厂',1,1,1,'2026-03-31 19:03:14','106','王磊'),(2,'2026-03-31 11:03:14','物料编号2','芝士粉','调味原料','乳酪制品厂',2,2,2,'2026-03-31 19:03:14','103','李静'),(3,'2026-03-31 11:03:14','物料编号3','抹茶粉','调味原料','日式抹茶制品厂',3,3,3,'2026-03-31 19:03:14','104','刘强'),(4,'2026-03-31 11:03:14','物料编号4','红豆沙','加料原料','东北杂粮食品厂',4,4,4,'2026-03-31 19:03:14','105','刘洋'),(5,'2026-03-31 11:03:14','物料编号5','椰果粒','加料原料','海南热带食品厂',5,5,5,'2026-03-31 19:03:14','107','张伟'),(6,'2026-03-31 11:03:14','物料编号6','植脂末','奶基原料','东方食品添加剂厂',6,6,6,'2026-03-31 19:03:14','108','张雨'),(7,'2026-03-31 11:03:14','物料编号7','茉莉绿茶','茶叶基底','浙南茶品有限公司',7,7,7,'2026-03-31 19:03:14','102','王强'),(8,'2026-03-31 11:03:14','物料编号8','阿萨姆红茶','茶叶基底','闽东茶叶加工厂',8,8,8,'2026-03-31 19:03:14','101','赵伟'),(9,'2026-03-31 11:08:36','8888888888','阿萨姆红茶','茶叶基底','闽东茶叶加工厂',3,8,24,'2026-03-31 19:08:32','111','李悦');
/*!40000 ALTER TABLE `chukuwuliao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussnaichashangcheng`
--

DROP TABLE IF EXISTS `discussnaichashangcheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussnaichashangcheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='奶茶商城评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussnaichashangcheng`
--

LOCK TABLES `discussnaichashangcheng` WRITE;
/*!40000 ALTER TABLE `discussnaichashangcheng` DISABLE KEYS */;
INSERT INTO `discussnaichashangcheng` VALUES (1,'2026-03-31 11:15:00',9,1774955463618,'upload/1774955462673_85.jpeg','222','<p>测试</p>',NULL,0,0,0,NULL,NULL),(2,'2026-03-31 11:15:11',9,1774955463618,'upload/1774955462673_85.jpeg','222','<p>项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网</p>',NULL,0,0,0,NULL,NULL);
/*!40000 ALTER TABLE `discussnaichashangcheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gongyingshang`
--

DROP TABLE IF EXISTS `gongyingshang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `gongyingshang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gongyingshang` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '供应商',
  `dizhi` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `fuzerenxingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '负责人姓名',
  `zhuxiaochanpin` longtext COLLATE utf8mb4_unicode_ci COMMENT '注销产品',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='供应商';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gongyingshang`
--

LOCK TABLES `gongyingshang` WRITE;
/*!40000 ALTER TABLE `gongyingshang` DISABLE KEYS */;
INSERT INTO `gongyingshang` VALUES (1,'2026-03-31 11:03:14','台湾风味食品厂','台湾风味食品厂','13434567890','徐敏','珍珠粉圆'),(2,'2026-03-31 11:03:14','乳酪制品厂','乳酪制品厂','13445678901','朱琳','芝士粉'),(3,'2026-03-31 11:03:14','日式抹茶制品厂','日式抹茶制品厂','13589012345','孙颖','抹茶粉'),(4,'2026-03-31 11:03:14','东北杂粮食品厂','东北杂粮食品厂','13489012345','刘强','红豆沙'),(5,'2026-03-31 11:03:14','海南热带食品厂','海南热带食品厂','13456789012','何敏','椰果粒'),(6,'2026-03-31 11:03:14','东方食品添加剂厂','东方食品添加剂厂','13412345678','张鹏','植脂末'),(7,'2026-03-31 11:03:14','浙南茶品有限公司','浙南茶品有限公司','13545678901','宋琳','茉莉绿茶'),(8,'2026-03-31 11:03:14','闽东茶叶加工厂','闽东茶叶加工厂','13501234567','梁杰','阿萨姆红茶');
/*!40000 ALTER TABLE `gongyingshang` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `naichaleibie`
--

DROP TABLE IF EXISTS `naichaleibie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `naichaleibie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `naichaleibie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '奶茶类别',
  PRIMARY KEY (`id`),
  UNIQUE KEY `naichaleibie` (`naichaleibie`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='奶茶类别';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `naichaleibie`
--

LOCK TABLES `naichaleibie` WRITE;
/*!40000 ALTER TABLE `naichaleibie` DISABLE KEYS */;
INSERT INTO `naichaleibie` VALUES (1,'2026-03-31 11:03:14','果茶'),(2,'2026-03-31 11:03:14','经典奶茶'),(3,'2026-03-31 11:03:14','烧仙草'),(4,'2026-03-31 11:03:14','奶茶'),(5,'2026-03-31 11:03:15','奶露'),(6,'2026-03-31 11:03:15','冰沙'),(7,'2026-03-31 11:03:15','甜品奶茶');
/*!40000 ALTER TABLE `naichaleibie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `naichashangcheng`
--

DROP TABLE IF EXISTS `naichashangcheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `naichashangcheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `naichamingcheng` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '奶茶名称',
  `naichaleibie` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '奶茶类别',
  `naichatupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '奶茶图片',
  `yinpinguige` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '饮品规格',
  `naichakouwei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '奶茶口味',
  `naichatese` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '奶茶特色',
  `onelimittimes` int(11) DEFAULT NULL COMMENT '单限',
  `alllimittimes` int(11) DEFAULT NULL COMMENT '库存',
  `peiliaobiao` longtext COLLATE utf8mb4_unicode_ci COMMENT '配料表',
  `naichajieshao` longtext COLLATE utf8mb4_unicode_ci COMMENT '奶茶介绍',
  `yuangonggonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  `sales` int(11) DEFAULT NULL COMMENT '销售',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `price` double NOT NULL COMMENT '价格',
  `onshelves` int(11) DEFAULT '1' COMMENT '是否上架(1:上架，0:下架)',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  KEY `naichashangcheng_price` (`price`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='奶茶商城';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `naichashangcheng`
--

LOCK TABLES `naichashangcheng` WRITE;
/*!40000 ALTER TABLE `naichashangcheng` DISABLE KEYS */;
INSERT INTO `naichashangcheng` VALUES (1,'2026-03-31 11:03:15','青提玉露','果茶','upload/naichashangcheng_青提玉露1.jpg,upload/naichashangcheng_青提玉露2.jpg,upload/naichashangcheng_青提玉露3.jpg','中杯','清甜微酸','青提果肉爆汁感',1,99,'阳光玫瑰青提+茉莉绿茶+脆波波','青提果肉爆汁感','106','王磊',1,'2026-03-31 19:03:15',0,99.9,1,2),(2,'2026-03-31 11:03:15','珍珠奶茶','经典奶茶','upload/naichashangcheng_珍珠奶茶1.jpg,upload/naichashangcheng_珍珠奶茶2.jpg,upload/naichashangcheng_珍珠奶茶3.jpg','中杯','香甜醇厚','平价经典款',2,97,'珍珠+奶茶','平价经典款','103','李静',2,'2026-03-31 19:03:15',0,99.9,1,2),(3,'2026-03-31 11:03:15','桃桃乌龙','果茶','upload/naichashangcheng_桃桃乌龙1.jpg,upload/naichashangcheng_桃桃乌龙2.jpg,upload/naichashangcheng_桃桃乌龙3.jpg','中杯','桃香清新','水蜜桃清香扑鼻',3,99,'水蜜桃果肉+乌龙茶+冻冻','水蜜桃清香扑鼻','104','刘强',3,'2026-03-31 19:03:15',0,99.9,1,3),(4,'2026-03-31 11:03:15','芋圆烧仙草','烧仙草','upload/naichashangcheng_芋圆烧仙草1.jpg,upload/naichashangcheng_芋圆烧仙草2.jpg,upload/naichashangcheng_芋圆烧仙草3.jpg','大杯','Q弹软糯','多种小料丰富口感',4,95,'手工芋圆+仙草冻+奶茶','多种小料丰富口感','105','刘洋',4,'2026-03-31 19:03:15',0,99.9,1,5),(5,'2026-03-31 11:03:15','红豆奶茶','奶茶','upload/naichashangcheng_红豆奶茶1.jpg,upload/naichashangcheng_红豆奶茶2.jpg,upload/naichashangcheng_红豆奶茶3.jpg','中杯','香甜软糯','红豆颗粒分明',5,99,'蜜红豆+奶茶','红豆颗粒分明','107','张伟',5,'2026-03-31 19:03:15',0,99.9,1,6),(6,'2026-03-31 11:03:15','草莓奶露','奶露','upload/naichashangcheng_草莓奶露1.jpg,upload/naichashangcheng_草莓奶露2.jpg,upload/naichashangcheng_草莓奶露3.jpg','大杯','奶香浓郁','奶盖咸甜适中',6,99,'草莓酱+鲜奶+奶盖','奶盖咸甜适中','108','张雨',6,'2026-03-31 19:03:15',0,99.9,1,6),(7,'2026-03-31 11:03:15','抹茶星冰乐','冰沙','upload/naichashangcheng_抹茶星冰乐1.jpg,upload/naichashangcheng_抹茶星冰乐2.jpg,upload/naichashangcheng_抹茶星冰乐3.jpg','大杯','冰爽绵密','冰沙细腻无冰渣',7,99,'抹茶粉+牛奶+冰块','冰沙细腻无冰渣','102','王强',7,'2026-03-31 19:03:15',0,99.9,1,7),(8,'2026-03-31 11:03:15','杨枝甘露','甜品奶茶','upload/naichashangcheng_杨枝甘露1.jpg,upload/naichashangcheng_杨枝甘露2.jpg,upload/naichashangcheng_杨枝甘露3.jpg','大杯','芒果香甜','西柚颗粒爆酸',8,99,'台农芒果+西柚粒+椰奶','西柚颗粒爆酸','101','赵伟',8,'2026-03-31 19:03:15',0,99.9,1,8),(9,'2026-03-31 11:09:26','珍珠奶茶','经典奶茶','upload/1774955341572_806.jpg','中杯','测试','测试',10,96,'项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网','<p>项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网项目的完美演示必须配合真实的数据体现，会有不一样的观感!真实数据取材请使用百度搜索或者淘宝网</p>','111','李悦',4,NULL,2,16,1,1);
/*!40000 ALTER TABLE `naichashangcheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `naichawuliao`
--

DROP TABLE IF EXISTS `naichawuliao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `naichawuliao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `wuliaobianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料编号',
  `wuliaomingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料名称',
  `wuliaofenlei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料分类',
  `cunfangweizhi` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '存放位置',
  `shoujia` double DEFAULT NULL COMMENT '售价',
  `gongyingshang` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '供应商',
  `chengben` double DEFAULT NULL COMMENT '成本',
  `shuliang` int(11) NOT NULL COMMENT '数量',
  `wuliaoxiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '物料详情',
  PRIMARY KEY (`id`),
  UNIQUE KEY `wuliaobianhao` (`wuliaobianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='奶茶物料';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `naichawuliao`
--

LOCK TABLES `naichawuliao` WRITE;
/*!40000 ALTER TABLE `naichawuliao` DISABLE KEYS */;
INSERT INTO `naichawuliao` VALUES (1,'2026-03-31 11:03:14','1111111111','珍珠粉圆','加料原料','台湾风味食品厂',1,'台湾风味食品厂',1,1,'选用木薯淀粉和黑糖制成煮后软糯弹牙不易粘连'),(2,'2026-03-31 11:03:14','2222222222','芝士粉','调味原料','乳酪制品厂',2,'乳酪制品厂',2,2,'采用优质芝士研磨制成咸香浓郁易打发口感醇厚'),(3,'2026-03-31 11:03:14','3333333333','抹茶粉','调味原料','日式抹茶制品厂',3,'日式抹茶制品厂',3,3,'采用蒸青绿茶研磨制成色泽翠绿香气浓郁口感醇厚'),(4,'2026-03-31 11:03:14','4444444444','红豆沙','加料原料','东北杂粮食品厂',4,'东北杂粮食品厂',4,4,'选用东北红小豆蜜渍制成口感绵密甜度适中'),(5,'2026-03-31 11:03:14','5555555555','椰果粒','加料原料','海南热带食品厂',5,'海南热带食品厂',5,5,'采用椰子水发酵制成口感脆爽清甜可口不含防腐剂'),(6,'2026-03-31 11:03:14','6666666666','植脂末','奶基原料','东方食品添加剂厂',6,'东方食品添加剂厂',6,6,'采用植物油和乳清粉制成不含胆固醇口感顺滑'),(7,'2026-03-31 11:03:14','7777777777','茉莉绿茶','茶叶基底','浙南茶品有限公司',7,'浙南茶品有限公司',7,7,'以优质绿茶为基底窨制茉莉鲜花香气清新自然口感清爽'),(8,'2026-03-31 11:03:14','8888888888','阿萨姆红茶','茶叶基底','闽东茶叶加工厂',8,'闽东茶叶加工厂',8,105,'采摘阿萨姆地区春茶鲜叶发酵烘焙后香气浓郁汤色红亮');
/*!40000 ALTER TABLE `naichawuliao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `orders` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `orderid` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单编号',
  `goodid` bigint(20) NOT NULL COMMENT '商品id',
  `goodname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goodtype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `buynumber` int(11) DEFAULT NULL COMMENT '购买数量',
  `price` double DEFAULT NULL COMMENT '单价',
  `total` double DEFAULT NULL COMMENT '总价',
  `type` int(11) DEFAULT NULL COMMENT '支付类型',
  `status` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单状态',
  `address` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `tel` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `consignee` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '收货人',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT 'naichashangcheng' COMMENT '商品表名',
  `logistics` longtext COLLATE utf8mb4_unicode_ci COMMENT '物流',
  `yuangonggonghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商户名称',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户角色',
  `returnreason` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '退货原因',
  `ordertype` int(11) DEFAULT NULL COMMENT '订单类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `orderid` (`orderid`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (1,'2026-03-31 11:11:49','2026331191146971',5,'红豆奶茶','奶茶','upload/naichashangcheng_红豆奶茶1.jpg',2,99.9,199.8,1,'已取消','江苏省-无锡市-市辖区-测试','13614714714','222','11',1774955463618,'naichashangcheng',NULL,'107','',NULL,'yonghu',NULL,1),(2,'2026-03-31 11:12:38','2026331191236665',5,'红豆奶茶','奶茶','upload/naichashangcheng_红豆奶茶1.jpg',5,99.9,499.5,1,'已退款','江苏省-无锡市-市辖区-测试','13614714714','222','11',1774955463618,'naichashangcheng',NULL,'107','',NULL,'yonghu',NULL,1),(3,'2026-03-31 11:12:38','2026331191236666',2,'珍珠奶茶','经典奶茶','upload/naichashangcheng_珍珠奶茶1.jpg',2,99.9,199.8,1,'已支付','江苏省-无锡市-市辖区-测试','13614714714','222','11',1774955463618,'naichashangcheng',NULL,'103','',NULL,'yonghu',NULL,1),(4,'2026-03-31 11:12:38','2026331191236667',4,'芋圆烧仙草','烧仙草','upload/naichashangcheng_芋圆烧仙草1.jpg',2,99.9,199.8,1,'已支付','江苏省-无锡市-市辖区-测试','13614714714','222','11',1774955463618,'naichashangcheng',NULL,'105','',NULL,'yonghu',NULL,1),(5,'2026-03-31 11:13:06','202633119134626',4,'芋圆烧仙草','烧仙草','upload/naichashangcheng_芋圆烧仙草1.jpg',2,99.9,199.8,1,'已支付','','','','11',1774955463618,'naichashangcheng',NULL,'105','',NULL,'yonghu',NULL,2),(6,'2026-03-31 11:13:23','2026331191321357',9,'珍珠奶茶','经典奶茶','upload/1774955341572_806.jpg',2,16,32,1,'已完成','','','','11',1774955463618,'naichashangcheng',NULL,'111','',NULL,'yonghu',NULL,2),(7,'2026-03-31 11:14:31','2026331191429425',9,'珍珠奶茶','经典奶茶','upload/1774955341572_806.jpg',2,16,32,1,'已完成','江苏省-无锡市-市辖区-测试','13614714714','222','22',1774955463618,'naichashangcheng',NULL,'111','',NULL,'yonghu',NULL,1);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pandianxinxi`
--

DROP TABLE IF EXISTS `pandianxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `pandianxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `wuliaobianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料编号',
  `wuliaomingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料名称',
  `wuliaofenlei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料分类',
  `cunfangweizhi` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '存放位置',
  `shuliang` int(11) NOT NULL COMMENT '数量',
  `pandianbeizhu` longtext COLLATE utf8mb4_unicode_ci COMMENT '盘点备注',
  `gengxinshijian` datetime DEFAULT NULL COMMENT '更新时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='盘点信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pandianxinxi`
--

LOCK TABLES `pandianxinxi` WRITE;
/*!40000 ALTER TABLE `pandianxinxi` DISABLE KEYS */;
INSERT INTO `pandianxinxi` VALUES (1,'2026-03-31 11:03:14','物料编号1','珍珠粉圆','加料原料','台湾风味食品厂',1,'盘点备注1','2026-03-31 19:03:14','106','王磊'),(2,'2026-03-31 11:03:14','物料编号2','芝士粉','调味原料','乳酪制品厂',2,'盘点备注2','2026-03-31 19:03:14','103','李静'),(3,'2026-03-31 11:03:14','物料编号3','抹茶粉','调味原料','日式抹茶制品厂',3,'盘点备注3','2026-03-31 19:03:14','104','刘强'),(4,'2026-03-31 11:03:14','物料编号4','红豆沙','加料原料','东北杂粮食品厂',4,'盘点备注4','2026-03-31 19:03:14','105','刘洋'),(5,'2026-03-31 11:03:14','物料编号5','椰果粒','加料原料','海南热带食品厂',5,'盘点备注5','2026-03-31 19:03:14','107','张伟'),(6,'2026-03-31 11:03:14','物料编号6','植脂末','奶基原料','东方食品添加剂厂',6,'盘点备注6','2026-03-31 19:03:14','108','张雨'),(7,'2026-03-31 11:03:14','物料编号7','茉莉绿茶','茶叶基底','浙南茶品有限公司',7,'盘点备注7','2026-03-31 19:03:14','102','王强'),(8,'2026-03-31 11:03:14','物料编号8','阿萨姆红茶','茶叶基底','闽东茶叶加工厂',8,'盘点备注8','2026-03-31 19:03:14','101','赵伟');
/*!40000 ALTER TABLE `pandianxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `popupremind`
--

DROP TABLE IF EXISTS `popupremind`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `popupremind` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '发布人id',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '个人' COMMENT '类型',
  `brief` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `remindtime` datetime DEFAULT NULL COMMENT '提醒时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='弹窗提醒';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `popupremind`
--

LOCK TABLES `popupremind` WRITE;
/*!40000 ALTER TABLE `popupremind` DISABLE KEYS */;
INSERT INTO `popupremind` VALUES (1,'2026-03-31 11:03:15',1,'角色1','标题1','个人','简介1','内容1','2026-03-31 19:03:15'),(2,'2026-03-31 11:03:15',2,'角色2','标题2','个人','简介2','内容2','2026-03-31 19:03:15'),(3,'2026-03-31 11:03:15',3,'角色3','标题3','个人','简介3','内容3','2026-03-31 19:03:15'),(4,'2026-03-31 11:03:15',4,'角色4','标题4','个人','简介4','内容4','2026-03-31 19:03:15'),(5,'2026-03-31 11:03:15',5,'角色5','标题5','个人','简介5','内容5','2026-03-31 19:03:15'),(6,'2026-03-31 11:03:15',6,'角色6','标题6','个人','简介6','内容6','2026-03-31 19:03:15'),(7,'2026-03-31 11:03:15',7,'角色7','标题7','个人','简介7','内容7','2026-03-31 19:03:15'),(8,'2026-03-31 11:03:15',8,'角色8','标题8','个人','简介8','内容8','2026-03-31 19:03:15');
/*!40000 ALTER TABLE `popupremind` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rukuwuliao`
--

DROP TABLE IF EXISTS `rukuwuliao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `rukuwuliao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `wuliaobianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料编号',
  `wuliaomingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料名称',
  `wuliaofenlei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '物料分类',
  `cunfangweizhi` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '存放位置',
  `gongyingshang` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '供应商',
  `shuliang` int(11) DEFAULT NULL COMMENT '数量',
  `chengben` double DEFAULT NULL COMMENT '成本',
  `zongjine` double DEFAULT NULL COMMENT '总金额',
  `rukushijian` datetime DEFAULT NULL COMMENT '入库时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='入库物料';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rukuwuliao`
--

LOCK TABLES `rukuwuliao` WRITE;
/*!40000 ALTER TABLE `rukuwuliao` DISABLE KEYS */;
INSERT INTO `rukuwuliao` VALUES (1,'2026-03-31 11:03:14','物料编号1','珍珠粉圆','加料原料','台湾风味食品厂','台湾风味食品厂',1,1,1,'2026-03-31 19:03:14','106','王磊'),(2,'2026-03-31 11:03:14','物料编号2','芝士粉','调味原料','乳酪制品厂','乳酪制品厂',2,2,2,'2026-03-31 19:03:14','103','李静'),(3,'2026-03-31 11:03:14','物料编号3','抹茶粉','调味原料','日式抹茶制品厂','日式抹茶制品厂',3,3,3,'2026-03-31 19:03:14','104','刘强'),(4,'2026-03-31 11:03:14','物料编号4','红豆沙','加料原料','东北杂粮食品厂','东北杂粮食品厂',4,4,4,'2026-03-31 19:03:14','105','刘洋'),(5,'2026-03-31 11:03:14','物料编号5','椰果粒','加料原料','海南热带食品厂','海南热带食品厂',5,5,5,'2026-03-31 19:03:14','107','张伟'),(6,'2026-03-31 11:03:14','物料编号6','植脂末','奶基原料','东方食品添加剂厂','东方食品添加剂厂',6,6,6,'2026-03-31 19:03:14','108','张雨'),(7,'2026-03-31 11:03:14','物料编号7','茉莉绿茶','茶叶基底','浙南茶品有限公司','浙南茶品有限公司',7,7,7,'2026-03-31 19:03:14','102','王强'),(8,'2026-03-31 11:03:14','物料编号8','阿萨姆红茶','茶叶基底','闽东茶叶加工厂','闽东茶叶加工厂',8,8,8,'2026-03-31 19:03:14','101','赵伟'),(9,'2026-03-31 11:08:31','8888888888','阿萨姆红茶','茶叶基底','闽东茶叶加工厂','闽东茶叶加工厂',100,8,800,'2026-03-31 19:08:25','111','李悦');
/*!40000 ALTER TABLE `rukuwuliao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (1,'2026-03-31 11:07:57',1774955273612,1,'popupremind','标题1',NULL,'61',NULL,NULL),(2,'2026-03-31 11:07:57',1774955273612,2,'popupremind','标题2',NULL,'61',NULL,NULL),(3,'2026-03-31 11:07:57',1774955273612,3,'popupremind','标题3',NULL,'61',NULL,NULL),(4,'2026-03-31 11:07:57',1774955273612,4,'popupremind','标题4',NULL,'61',NULL,NULL),(5,'2026-03-31 11:07:57',1774955273612,5,'popupremind','标题5',NULL,'61',NULL,NULL),(6,'2026-03-31 11:07:57',1774955273612,6,'popupremind','标题6',NULL,'61',NULL,NULL),(7,'2026-03-31 11:07:57',1774955273612,7,'popupremind','标题7',NULL,'61',NULL,NULL),(8,'2026-03-31 11:07:57',1774955273612,8,'popupremind','标题8',NULL,'61',NULL,NULL),(9,'2026-03-31 11:11:30',1774955463618,5,'naichashangcheng','红豆奶茶','upload/naichashangcheng_红豆奶茶1.jpg','1','奶茶',NULL),(10,'2026-03-31 11:12:24',1774955463618,1,'naichashangcheng','青提玉露','upload/naichashangcheng_青提玉露1.jpg','1','果茶',NULL),(11,'2026-03-31 11:12:57',1774955463618,4,'naichashangcheng','芋圆烧仙草','upload/naichashangcheng_芋圆烧仙草1.jpg','1','烧仙草',NULL),(12,'2026-03-31 11:13:17',1774955463618,9,'naichashangcheng','珍珠奶茶','upload/1774955341572_806.jpg','1','经典奶茶',NULL);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=79 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1774955273612,'111','yuangong','管理员','z72xdjkd2bpl0wo24xmxlar5ar5c4tsw','2026-03-31 11:07:57','2026-03-31 12:13:41'),(2,1,'admin','users','管理员','l1z2vo6kknx1u290skbqx3mo2oupusty','2026-03-31 11:09:41','2026-03-31 12:15:29'),(3,1774955463618,'222','yonghu','用户','3ah63rb6c8ipw44yr3wupkby3hlsb1an','2026-03-31 11:11:07','2026-03-31 12:14:23');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tongzhigonggao`
--

DROP TABLE IF EXISTS `tongzhigonggao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tongzhigonggao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gonggaobiaoti` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公告标题',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `jianjie` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `gonggaoneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '公告内容',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tongzhigonggao`
--

LOCK TABLES `tongzhigonggao` WRITE;
/*!40000 ALTER TABLE `tongzhigonggao` DISABLE KEYS */;
INSERT INTO `tongzhigonggao` VALUES (1,'2026-03-31 11:03:15','奶茶原料升级公告','upload/tongzhigonggao_fengmian1.jpg,upload/tongzhigonggao_fengmian2.jpg,upload/tongzhigonggao_fengmian3.jpg','2026-03-31 19:03:15','更换优质奶源与茶叶原料','提升口感与健康标准',1),(2,'2026-03-31 11:03:15','新店开业优惠','upload/tongzhigonggao_fengmian2.jpg,upload/tongzhigonggao_fengmian3.jpg,upload/tongzhigonggao_fengmian4.jpg','2026-03-31 19:03:15','新开门店开业活动','前三天买饮品送小料',2),(3,'2026-03-31 11:03:15','门店营业时间变更通知','upload/tongzhigonggao_fengmian3.jpg,upload/tongzhigonggao_fengmian4.jpg,upload/tongzhigonggao_fengmian5.jpg','2026-03-31 19:03:15','调整部分门店营业时间','工作日延长周末提前半小时营业',3),(4,'2026-03-31 11:03:15','开学季学生优惠','upload/tongzhigonggao_fengmian4.jpg,upload/tongzhigonggao_fengmian5.jpg,upload/tongzhigonggao_fengmian6.jpg','2026-03-31 19:03:15','针对学生推出优惠','凭学生证立减两元',4),(5,'2026-03-31 11:03:15','会员积分兑换规则调整','upload/tongzhigonggao_fengmian5.jpg,upload/tongzhigonggao_fengmian6.jpg,upload/tongzhigonggao_fengmian7.jpg','2026-03-31 19:03:15','修改会员积分获取与兑换标准','积分有效期延长兑换门槛降低',5),(6,'2026-03-31 11:03:15','积分清零提醒','upload/tongzhigonggao_fengmian6.jpg,upload/tongzhigonggao_fengmian7.jpg,upload/tongzhigonggao_fengmian8.jpg','2026-03-31 19:03:15','年度积分即将到期','请在月底前完成兑换',6),(7,'2026-03-31 11:03:15','奶茶口味反馈征集','upload/tongzhigonggao_fengmian7.jpg,upload/tongzhigonggao_fengmian8.jpg,upload/tongzhigonggao_fengmian1.jpg','2026-03-31 19:03:15','收集顾客口味建议','采纳后赠送免费饮品',7),(8,'2026-03-31 11:03:15','奶茶杯身样式更新','upload/tongzhigonggao_fengmian8.jpg,upload/tongzhigonggao_fengmian1.jpg,upload/tongzhigonggao_fengmian2.jpg','2026-03-31 19:03:15','更换全新设计包装杯身','采用环保可降解材质',8);
/*!40000 ALTER TABLE `tongzhigonggao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-03-31 11:03:15','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wuliaofenlei`
--

DROP TABLE IF EXISTS `wuliaofenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wuliaofenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `wuliaofenlei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料分类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `wuliaofenlei` (`wuliaofenlei`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='物料分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wuliaofenlei`
--

LOCK TABLES `wuliaofenlei` WRITE;
/*!40000 ALTER TABLE `wuliaofenlei` DISABLE KEYS */;
INSERT INTO `wuliaofenlei` VALUES (1,'2026-03-31 11:03:14','加料原料'),(2,'2026-03-31 11:03:14','调味原料'),(3,'2026-03-31 11:03:14','奶基原料'),(4,'2026-03-31 11:03:14','茶叶基底'),(9,'2026-03-31 11:08:20','珍珠');
/*!40000 ALTER TABLE `wuliaofenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `money` double DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1774955463619 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2026-03-31 11:03:14','008','吴磊','123456','男','15187654321','upload/yonghu_touxiang1.jpg',200),(12,'2026-03-31 11:03:14','004','徐婷','123456','男','13654321098','upload/yonghu_touxiang2.jpg',200),(13,'2026-03-31 11:03:14','005','高雪','123456','男','13765432109','upload/yonghu_touxiang3.jpg',200),(14,'2026-03-31 11:03:14','001','郑晓琳','123456','男','15267890123','upload/yonghu_touxiang4.jpg',200),(15,'2026-03-31 11:03:14','002','陈浩','123456','男','13189012345','upload/yonghu_touxiang5.jpg',200),(16,'2026-03-31 11:03:14','006','王若曦','123456','女','15178901234','upload/yonghu_touxiang6.jpg',200),(17,'2026-03-31 11:03:14','003','欧阳晨','123456','女','15212345678','upload/yonghu_touxiang7.jpg',200),(18,'2026-03-31 11:03:14','007','杨洁','123456','男','15012345678','upload/yonghu_touxiang8.jpg',200),(1774955463618,'2026-03-31 11:11:03','222','李玉也','222','女','13614714714','upload/1774955462673_85.jpeg',212549.6);
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuangong`
--

DROP TABLE IF EXISTS `yuangong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuangong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
  `xingbie` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `money` double DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yuangonggonghao` (`yuangonggonghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1774955273613 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuangong`
--

LOCK TABLES `yuangong` WRITE;
/*!40000 ALTER TABLE `yuangong` DISABLE KEYS */;
INSERT INTO `yuangong` VALUES (21,'2026-03-31 11:03:14','106','王磊','123456','男','13434567890','upload/yuangong_touxiang1.jpg',200),(22,'2026-03-31 11:03:14','103','李静','123456','男','13445678901','upload/yuangong_touxiang2.jpg',200),(23,'2026-03-31 11:03:14','104','刘强','123456','男','13589012345','upload/yuangong_touxiang3.jpg',200),(24,'2026-03-31 11:03:14','105','刘洋','123456','男','13489012345','upload/yuangong_touxiang4.jpg',200),(25,'2026-03-31 11:03:14','107','张伟','123456','男','13456789012','upload/yuangong_touxiang5.jpg',200),(26,'2026-03-31 11:03:14','108','张雨','123456','女','13412345678','upload/yuangong_touxiang6.jpg',200),(27,'2026-03-31 11:03:14','102','王强','123456','女','13545678901','upload/yuangong_touxiang7.jpg',200),(28,'2026-03-31 11:03:14','101','赵伟','123456','男','13501234567','upload/yuangong_touxiang8.jpg',200),(1774955273612,'2026-03-31 11:07:53','111','李悦','111','女','13614714714','upload/1774955273039_311.jpeg',0);
/*!40000 ALTER TABLE `yuangong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuangongkaoqin`
--

DROP TABLE IF EXISTS `yuangongkaoqin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuangongkaoqin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  `zhicheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '职称',
  `chuqinshijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '出勤时间',
  `qingjiatianshu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请假天数',
  `pingshijiaban` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '平时加班',
  `zhoumojiaban` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '周末加班',
  `jiejiarijiaban` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '节假日加班',
  `chidaocishu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '迟到次数',
  `zaotuicishu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '早退次数',
  `queqintianshu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '缺勤天数',
  `chuchatianshu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '出差天数',
  `dengjishijian` datetime DEFAULT NULL COMMENT '登记时间',
  `beizhu` longtext COLLATE utf8mb4_unicode_ci COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工考勤';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuangongkaoqin`
--

LOCK TABLES `yuangongkaoqin` WRITE;
/*!40000 ALTER TABLE `yuangongkaoqin` DISABLE KEYS */;
INSERT INTO `yuangongkaoqin` VALUES (1,'2026-03-31 11:03:15','106','王磊','职称1','出勤时间1','请假天数1','平时加班1','周末加班1','节假日加班1','迟到次数1','早退次数1','缺勤天数1','出差天数1','2026-03-31 19:03:15','备注1'),(2,'2026-03-31 11:03:15','103','李静','职称2','出勤时间2','请假天数2','平时加班2','周末加班2','节假日加班2','迟到次数2','早退次数2','缺勤天数2','出差天数2','2026-03-31 19:03:15','备注2'),(3,'2026-03-31 11:03:15','104','刘强','职称3','出勤时间3','请假天数3','平时加班3','周末加班3','节假日加班3','迟到次数3','早退次数3','缺勤天数3','出差天数3','2026-03-31 19:03:15','备注3'),(4,'2026-03-31 11:03:15','105','刘洋','职称4','出勤时间4','请假天数4','平时加班4','周末加班4','节假日加班4','迟到次数4','早退次数4','缺勤天数4','出差天数4','2026-03-31 19:03:15','备注4'),(5,'2026-03-31 11:03:15','107','张伟','职称5','出勤时间5','请假天数5','平时加班5','周末加班5','节假日加班5','迟到次数5','早退次数5','缺勤天数5','出差天数5','2026-03-31 19:03:15','备注5'),(6,'2026-03-31 11:03:15','108','张雨','职称6','出勤时间6','请假天数6','平时加班6','周末加班6','节假日加班6','迟到次数6','早退次数6','缺勤天数6','出差天数6','2026-03-31 19:03:15','备注6'),(7,'2026-03-31 11:03:15','102','王强','职称7','出勤时间7','请假天数7','平时加班7','周末加班7','节假日加班7','迟到次数7','早退次数7','缺勤天数7','出差天数7','2026-03-31 19:03:15','备注7'),(8,'2026-03-31 11:03:15','101','赵伟','职称8','出勤时间8','请假天数8','平时加班8','周末加班8','节假日加班8','迟到次数8','早退次数8','缺勤天数8','出差天数8','2026-03-31 19:03:15','备注8'),(9,'2026-03-31 11:10:06','111','李悦','测试','22','1','1','1','1','1','1','1','1','2026-03-31 19:09:55','11');
/*!40000 ALTER TABLE `yuangongkaoqin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuangongxinzi`
--

DROP TABLE IF EXISTS `yuangongxinzi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuangongxinzi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuangonggonghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工工号',
  `yuangongxingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '员工姓名',
  `zhicheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '职称',
  `yuefen` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '月份',
  `jibengongzi` double DEFAULT NULL COMMENT '基本工资',
  `jiangjin` double DEFAULT NULL COMMENT '奖金',
  `jixiao` double DEFAULT NULL COMMENT '绩效',
  `butie` double DEFAULT NULL COMMENT '补贴',
  `shifagongzi` double DEFAULT NULL COMMENT '实发工资',
  `beizhu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `tianjiashijian` datetime DEFAULT NULL COMMENT '添加时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工薪资';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuangongxinzi`
--

LOCK TABLES `yuangongxinzi` WRITE;
/*!40000 ALTER TABLE `yuangongxinzi` DISABLE KEYS */;
INSERT INTO `yuangongxinzi` VALUES (1,'2026-03-31 11:03:15','106','王磊','职称1','月份1',1,1,1,1,1,'备注1','2026-03-31 19:03:15'),(2,'2026-03-31 11:03:15','103','李静','职称2','月份2',2,2,2,2,2,'备注2','2026-03-31 19:03:15'),(3,'2026-03-31 11:03:15','104','刘强','职称3','月份3',3,3,3,3,3,'备注3','2026-03-31 19:03:15'),(4,'2026-03-31 11:03:15','105','刘洋','职称4','月份4',4,4,4,4,4,'备注4','2026-03-31 19:03:15'),(5,'2026-03-31 11:03:15','107','张伟','职称5','月份5',5,5,5,5,5,'备注5','2026-03-31 19:03:15'),(6,'2026-03-31 11:03:15','108','张雨','职称6','月份6',6,6,6,6,6,'备注6','2026-03-31 19:03:15'),(7,'2026-03-31 11:03:15','102','王强','职称7','月份7',7,7,7,7,7,'备注7','2026-03-31 19:03:15'),(8,'2026-03-31 11:03:15','101','赵伟','职称8','月份8',8,8,8,8,8,'备注8','2026-03-31 19:03:15'),(9,'2026-03-31 11:10:24','111','李悦','测试','2026/04',5000,11,11,11,5033,'11','2026-03-31 19:10:06');
/*!40000 ALTER TABLE `yuangongxinzi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-31 20:10:18
