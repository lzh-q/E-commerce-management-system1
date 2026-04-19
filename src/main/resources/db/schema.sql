-- 创建数据库
CREATE DATABASE IF NOT EXISTS `ecommerce_admin` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `ecommerce_admin`;

-- ==========================================
-- 系统管理相关表
-- ==========================================

-- 管理员用户表
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                            `username` varchar(64) NOT NULL COMMENT '登录账号',
                            `password` varchar(128) NOT NULL COMMENT 'BCrypt加密密文',
                            `nickname` varchar(64) DEFAULT NULL COMMENT '昵称',
                            `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
                            `email` varchar(64) DEFAULT NULL COMMENT '邮箱',
                            `mobile` varchar(20) DEFAULT NULL COMMENT '手机号',
                            `gender` tinyint DEFAULT '0' COMMENT '性别 0:未知 1:男 2:女',
                            `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                            `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';

-- 角色表
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                            `role_name` varchar(64) NOT NULL COMMENT '角色名称',
                            `role_code` varchar(64) NOT NULL COMMENT '角色编码',
                            `description` varchar(255) DEFAULT NULL COMMENT '角色描述',
                            `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                            `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 菜单表
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                            `parent_id` bigint DEFAULT '0' COMMENT '父菜单ID',
                            `menu_name` varchar(64) NOT NULL COMMENT '菜单名称',
                            `menu_type` tinyint NOT NULL DEFAULT '1' COMMENT '菜单类型 1:目录 2:菜单 3:按钮',
                            `path` varchar(255) DEFAULT NULL COMMENT '路由路径',
                            `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
                            `perms` varchar(128) DEFAULT NULL COMMENT '权限标识',
                            `icon` varchar(64) DEFAULT NULL COMMENT '菜单图标',
                            `sort` int DEFAULT '0' COMMENT '排序',
                            `visible` tinyint NOT NULL DEFAULT '1' COMMENT '是否可见 1:显示 0:隐藏',
                            `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                            `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单表';

-- 用户角色关联表
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
                                 `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `user_id` bigint NOT NULL COMMENT '用户ID',
                                 `role_id` bigint NOT NULL COMMENT '角色ID',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `uk_user_role` (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

-- 角色菜单关联表
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu` (
                                 `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `role_id` bigint NOT NULL COMMENT '角色ID',
                                 `menu_id` bigint NOT NULL COMMENT '菜单ID',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `uk_role_menu` (`role_id`,`menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色菜单关联表';

-- ==========================================
-- 商品中心相关表
-- ==========================================

-- 商品分类表
DROP TABLE IF EXISTS `pms_category`;
CREATE TABLE `pms_category` (
                                `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                `parent_id` bigint DEFAULT '0' COMMENT '父分类ID',
                                `name` varchar(64) NOT NULL COMMENT '分类名称',
                                `level` tinyint DEFAULT '1' COMMENT '分类层级',
                                `sort` int DEFAULT '0' COMMENT '排序',
                                `icon` varchar(255) DEFAULT NULL COMMENT '分类图标',
                                `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                                `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                                `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类表';

-- 品牌表
DROP TABLE IF EXISTS `pms_brand`;
CREATE TABLE `pms_brand` (
                             `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                             `name` varchar(64) NOT NULL COMMENT '品牌名称',
                             `logo` varchar(255) DEFAULT NULL COMMENT '品牌Logo',
                             `description` varchar(500) DEFAULT NULL COMMENT '品牌描述',
                             `sort` int DEFAULT '0' COMMENT '排序',
                             `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                             `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                             `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                             `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                             PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='品牌表';

-- 商品 SPU 表
DROP TABLE IF EXISTS `pms_spu`;
CREATE TABLE `pms_spu` (
                           `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                           `name` varchar(255) NOT NULL COMMENT '商品标题',
                           `subtitle` varchar(255) DEFAULT NULL COMMENT '副标题',
                           `category_id` bigint NOT NULL COMMENT '分类ID',
                           `brand_id` bigint DEFAULT NULL COMMENT '品牌ID',
                           `cover_image` varchar(500) DEFAULT NULL COMMENT '封面图片',
                           `images` json DEFAULT NULL COMMENT '商品图片列表JSON',
                           `description` text COMMENT '商品详情',
                           `publish_status` tinyint DEFAULT '0' COMMENT '上架状态 0:下架 1:上架',
                           `default_sku_id` bigint DEFAULT NULL COMMENT '默认SKU ID',
                           `min_price` decimal(10,2) DEFAULT NULL COMMENT '最低价格',
                           `max_price` decimal(10,2) DEFAULT NULL COMMENT '最高价格',
                           `sale_count` int DEFAULT '0' COMMENT '销量',
                           `view_count` int DEFAULT '0' COMMENT '浏览量',
                           `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                           `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                           PRIMARY KEY (`id`),
                           KEY `idx_category_id` (`category_id`),
                           KEY `idx_brand_id` (`brand_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品SPU表';

-- 商品 SKU 表
DROP TABLE IF EXISTS `pms_sku`;
CREATE TABLE `pms_sku` (
                           `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                           `spu_id` bigint NOT NULL COMMENT 'SPU ID',
                           `sku_code` varchar(64) NOT NULL COMMENT '商家SKU编码',
                           `price` decimal(10,2) NOT NULL COMMENT '售价',
                           `original_price` decimal(10,2) DEFAULT NULL COMMENT '原价',
                           `stock` int NOT NULL DEFAULT '0' COMMENT '库存',
                           `specs` json DEFAULT NULL COMMENT '规格参数JSON',
                           `image` varchar(500) DEFAULT NULL COMMENT 'SKU图片',
                           `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                           `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                           `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `uk_sku_code` (`sku_code`),
                           KEY `idx_spu_id` (`spu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品SKU表';

-- ==========================================
-- 订单中心相关表
-- ==========================================

-- 订单主表
DROP TABLE IF EXISTS `oms_order`;
CREATE TABLE `oms_order` (
                             `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                             `order_sn` varchar(32) NOT NULL COMMENT '订单号',
                             `member_id` bigint NOT NULL COMMENT '会员ID',
                             `total_amount` decimal(10,2) NOT NULL COMMENT '订单总金额',
                             `pay_amount` decimal(10,2) NOT NULL COMMENT '实际支付金额',
                             `freight_amount` decimal(10,2) DEFAULT '0.00' COMMENT '运费',
                             `coupon_amount` decimal(10,2) DEFAULT '0.00' COMMENT '优惠券金额',
                             `order_status` tinyint DEFAULT '0' COMMENT '订单状态 0:待付款 1:待发货 2:待收货 3:已完成 4:已取消 5:售后中',
                             `payment_type` tinyint DEFAULT NULL COMMENT '支付方式 1:支付宝 2:微信 3:银行卡',
                             `receiver_name` varchar(50) DEFAULT NULL COMMENT '收货人姓名',
                             `receiver_phone` varchar(20) DEFAULT NULL COMMENT '收货人电话',
                             `receiver_post_code` varchar(20) DEFAULT NULL COMMENT '收货人邮编',
                             `receiver_province` varchar(50) DEFAULT NULL COMMENT '省份',
                             `receiver_city` varchar(50) DEFAULT NULL COMMENT '城市',
                             `receiver_region` varchar(50) DEFAULT NULL COMMENT '区县',
                             `receiver_address` varchar(255) DEFAULT NULL COMMENT '详细地址',
                             `remark` varchar(500) DEFAULT NULL COMMENT '订单备注',
                             `payment_time` datetime DEFAULT NULL COMMENT '支付时间',
                             `delivery_time` datetime DEFAULT NULL COMMENT '发货时间',
                             `receive_time` datetime DEFAULT NULL COMMENT '收货时间',
                             `comment_time` datetime DEFAULT NULL COMMENT '评价时间',
                             `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                             `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                             `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                             PRIMARY KEY (`id`),
                             UNIQUE KEY `uk_order_sn` (`order_sn`),
                             KEY `idx_member_id` (`member_id`),
                             KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单表';

-- 订单商品明细表
DROP TABLE IF EXISTS `oms_order_item`;
CREATE TABLE `oms_order_item` (
                                  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                  `order_id` bigint NOT NULL COMMENT '订单ID',
                                  `order_sn` varchar(32) NOT NULL COMMENT '订单号',
                                  `spu_id` bigint NOT NULL COMMENT '商品SPU ID',
                                  `sku_id` bigint NOT NULL COMMENT '商品SKU ID',
                                  `spu_name` varchar(255) NOT NULL COMMENT '商品名称',
                                  `sku_specs` json DEFAULT NULL COMMENT 'SKU规格',
                                  `sku_image` varchar(500) DEFAULT NULL COMMENT 'SKU图片',
                                  `price` decimal(10,2) NOT NULL COMMENT '商品价格',
                                  `quantity` int NOT NULL DEFAULT '1' COMMENT '购买数量',
                                  `total_amount` decimal(10,2) NOT NULL COMMENT '小计金额',
                                  `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除 0:未删除 1:已删除',
                                  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                  PRIMARY KEY (`id`),
                                  KEY `idx_order_id` (`order_id`),
                                  KEY `idx_spu_id` (`spu_id`),
                                  KEY `idx_sku_id` (`sku_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单商品明细表';

-- 售后订单表
DROP TABLE IF EXISTS `oms_order_aftersale`;
CREATE TABLE `oms_order_aftersale` (
                                       `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                       `order_sn` varchar(32) NOT NULL COMMENT '订单号',
                                       `order_id` bigint NOT NULL COMMENT '订单ID',
                                       `spu_id` bigint NOT NULL COMMENT '商品SPU ID',
                                       `spu_name` varchar(255) NOT NULL COMMENT '商品名称',
                                       `refund_amount` decimal(10,2) NOT NULL COMMENT '退款金额',
                                       `reason` varchar(255) DEFAULT NULL COMMENT '退款原因',
                                       `description` text COMMENT '退款说明',
                                       `evidence_images` json DEFAULT NULL COMMENT '凭证图片JSON',
                                       `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态 0:申请中 1:已同意 2:已拒绝 3:已完成',
                                       `handle_remark` varchar(500) DEFAULT NULL COMMENT '处理备注',
                                       `handle_time` datetime DEFAULT NULL COMMENT '处理时间',
                                       `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
                                       `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                       `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                       PRIMARY KEY (`id`),
                                       KEY `idx_order_sn` (`order_sn`),
                                       KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='售后订单表';

-- ==========================================
-- 会员中心相关表
-- ==========================================

-- 会员表
DROP TABLE IF EXISTS `ums_member`;
CREATE TABLE `ums_member` (
                              `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                              `nickname` varchar(64) DEFAULT NULL COMMENT '会员昵称',
                              `mobile` varchar(20) NOT NULL COMMENT '手机号',
                              `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
                              `gender` tinyint DEFAULT '0' COMMENT '性别 0:未知 1:男 2:女',
                              `points` int DEFAULT '0' COMMENT '积分',
                              `balance` decimal(10,2) DEFAULT '0.00' COMMENT '余额',
                              `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:正常 0:禁用',
                              `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
                              `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                              `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                              PRIMARY KEY (`id`),
                              UNIQUE KEY `uk_mobile` (`mobile`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='会员表';

-- ==========================================
-- 营销中心相关表
-- ==========================================

-- 优惠券表
DROP TABLE IF EXISTS `sms_coupon`;
CREATE TABLE `sms_coupon` (
                              `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                              `name` varchar(128) NOT NULL COMMENT '优惠券名称',
                              `type` tinyint NOT NULL DEFAULT '1' COMMENT '类型 1:满减券 2:折扣券',
                              `amount` decimal(10,2) DEFAULT NULL COMMENT '面额（满减券）',
                              `discount` decimal(3,1) DEFAULT NULL COMMENT '折扣（折扣券）',
                              `min_amount` decimal(10,2) DEFAULT '0.00' COMMENT '使用门槛',
                              `total_count` int NOT NULL DEFAULT '0' COMMENT '发放数量',
                              `used_count` int NOT NULL DEFAULT '0' COMMENT '已使用数量',
                              `valid_start_time` datetime DEFAULT NULL COMMENT '有效期开始',
                              `valid_end_time` datetime DEFAULT NULL COMMENT '有效期结束',
                              `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 1:启用 0:禁用',
                              `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
                              `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                              `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                              PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='优惠券表';

-- ==========================================
-- 初始化数据
-- ==========================================

-- 插入默认管理员账号 (密码: admin123)
INSERT INTO `sys_user` (`username`, `password`, `nickname`, `status`)
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '超级管理员', 1);

-- 插入默认角色
INSERT INTO `sys_role` (`role_name`, `role_code`, `description`) VALUES
                                                                     ('超级管理员', 'ROLE_ADMIN', '拥有所有权限'),
                                                                     ('商品运营', 'ROLE_PRODUCT', '负责商品管理'),
                                                                     ('订单专员', 'ROLE_ORDER', '负责订单管理');

-- 分配管理员角色
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1);

-- 插入默认菜单
INSERT INTO `sys_menu` (`parent_id`, `menu_name`, `menu_type`, `path`, `component`, `perms`, `icon`, `sort`) VALUES
                                                                                                                 (0, '系统管理', 1, '/system', 'Layout', NULL, 'Setting', 1),
                                                                                                                 (0, '商品中心', 1, '/goods', 'Layout', NULL, 'ShoppingCart', 2),
                                                                                                                 (0, '订单中心', 1, '/order', 'Layout', NULL, 'Document', 3),
                                                                                                                 (0, '数据中心', 1, '/data', 'Layout', NULL, 'DataAnalysis', 4),
                                                                                                                 (1, '用户管理', 2, '/system/user', 'system/user/index', 'system:user:view', 'User', 1),
                                                                                                                 (1, '角色管理', 2, '/system/role', 'system/role/index', 'system:role:view', 'UserFilled', 2),
                                                                                                                 (1, '菜单管理', 2, '/system/menu', 'system/menu/index', 'system:menu:view', 'Menu', 3),
                                                                                                                 (2, '商品列表', 2, '/goods/list', 'goods/list/index', 'goods:product:view', 'Goods', 1),
                                                                                                                 (2, '商品分类', 2, '/goods/category', 'goods/category/index', 'goods:category:view', 'Grid', 2),
                                                                                                                 (3, '订单列表', 2, '/order/list', 'order/list/index', 'order:order:view', 'List', 1);

-- ==========================================
-- 测试数据 - 商品分类
-- ==========================================
INSERT INTO `pms_category` (`parent_id`, `name`, `level`, `sort`, `status`) VALUES
(0, '手机数码', 1, 1, 1),
(0, '电脑办公', 1, 2, 1),
(0, '家用电器', 1, 3, 1),
(1, '智能手机', 2, 1, 1),
(1, '平板电脑', 2, 2, 1),
(2, '笔记本', 2, 1, 1),
(2, '台式机', 2, 2, 1),
(3, '电视', 2, 1, 1),
(3, '空调', 2, 2, 1);

-- ==========================================
-- 测试数据 - 品牌
-- ==========================================
INSERT INTO `pms_brand` (`name`, `logo`, `description`, `sort`, `status`) VALUES
('小米', 'https://via.placeholder.com/100x50?text=MI', '小米品牌', 1, 1),
('华为', 'https://via.placeholder.com/100x50?text=Huawei', '华为品牌', 2, 1),
('苹果', 'https://via.placeholder.com/100x50?text=Apple', '苹果品牌', 3, 1),
('联想', 'https://via.placeholder.com/100x50?text=Lenovo', '联想品牌', 4, 1),
('戴尔', 'https://via.placeholder.com/100x50?text=Dell', '戴尔品牌', 5, 1);

-- ==========================================
-- 测试数据 - 商品SPU
-- ==========================================
INSERT INTO `pms_spu` (`category_id`, `brand_id`, `name`, `subtitle`, `cover_image`, `min_price`, `max_price`, `sale_count`, `publish_status`) VALUES
(4, 1, '小米13 Pro', '徕卡光学镜头，骁龙8 Gen2', 'https://via.placeholder.com/400x400?text=Mi13Pro', 4999.00, 5999.00, 1234, 1),
(4, 2, '华为Mate 60 Pro', '卫星通信，超可靠玄武架构', 'https://via.placeholder.com/400x400?text=Mate60', 6999.00, 7999.00, 987, 1),
(4, 3, 'iPhone 15 Pro', '钛金属设计，A17 Pro芯片', 'https://via.placeholder.com/400x400?text=iPhone15', 7999.00, 9999.00, 2345, 1),
(5, 1, '小米平板6 Pro', '12.4英寸大屏，骁龙8+ Gen1', 'https://via.placeholder.com/400x400?text=Pad6Pro', 2499.00, 3299.00, 654, 1),
(6, 4, '联想ThinkPad X1', '商务轻薄本，Intel i7', 'https://via.placeholder.com/400x400?text=X1', 8999.00, 12999.00, 432, 1),
(8, 1, '小米电视6', 'OLED屏幕，120Hz高刷', 'https://via.placeholder.com/400x400?text=TV6', 4999.00, 7999.00, 321, 1);

-- ==========================================
-- 测试数据 - 会员
-- ==========================================
INSERT INTO `ums_member` (`nickname`, `mobile`, `gender`, `points`, `balance`, `status`) VALUES
('张三', '13800138001', 1, 1200, 500.00, 1),
('李四', '13800138002', 2, 800, 300.00, 1),
('王五', '13800138003', 1, 2500, 1200.00, 1),
('赵六', '13800138004', 2, 500, 150.00, 1),
('孙七', '13800138005', 1, 3200, 2000.00, 1);

-- ==========================================
-- 测试数据 - 优惠券
-- ==========================================
INSERT INTO `sms_coupon` (`name`, `type`, `amount`, `discount`, `min_amount`, `total_count`, `used_count`, `valid_start_time`, `valid_end_time`, `status`) VALUES
('新人专享券', 1, 50.00, NULL, 299.00, 1000, 234, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1),
('满减优惠券', 1, 100.00, NULL, 599.00, 500, 123, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1),
('85折优惠券', 2, NULL, 8.5, 199.00, 800, 456, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1),
('限时特惠券', 1, 30.00, NULL, 99.00, 2000, 1234, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1);

-- ==========================================
-- 测试数据 - 订单
-- ==========================================
INSERT INTO `oms_order` (`order_sn`, `member_id`, `total_amount`, `pay_amount`, `freight_amount`, `order_status`, `payment_type`, `receiver_name`, `receiver_phone`, `receiver_province`, `receiver_city`, `receiver_region`, `receiver_address`) VALUES
('ORD202401010001', 1, 4999.00, 4999.00, 0.00, 2, 1, '张三', '13800138001', '广东省', '深圳市', '南山区', '科技园南路1号'),
('ORD202401020002', 2, 7999.00, 7899.00, 0.00, 3, 1, '李四', '13800138002', '北京市', '北京市', '海淀区', '中关村大街1号'),
('ORD202401030003', 3, 12998.00, 12898.00, 0.00, 4, 1, '王五', '13800138003', '上海市', '上海市', '浦东新区', '陆家嘴环路1号'),
('ORD202401040004', 4, 2499.00, 2449.00, 0.00, 1, 1, '赵六', '13800138004', '浙江省', '杭州市', '西湖区', '文三路1号'),
('ORD202401050005', 5, 8999.00, 8899.00, 0.00, 2, 1, '孙七', '13800138005', '江苏省', '南京市', '鼓楼区', '中山北路1号');

-- ==========================================
-- 测试数据 - 售后订单
-- ==========================================
INSERT INTO `oms_order_aftersale` (`order_sn`, `order_id`, `spu_id`, `spu_name`, `refund_amount`, `reason`, `description`, `status`) VALUES
('ORD202401010001', 1, 1, '小米13 Pro', 4999.00, '七天无理由退货', '商品未拆封，申请退货', 0),
('ORD202401020002', 2, 2, '华为Mate 60 Pro', 7999.00, '质量问题', '屏幕有坏点', 1),
('ORD202401030003', 3, 3, 'iPhone 15 Pro', 9999.00, '发错货', '订购的是黑色，收到的是白色', 3);
