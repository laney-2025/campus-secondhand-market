-- 校园二手交易平台管理 数据库初始化脚本
-- 兼容 MySQL 8.0，字符集 utf8mb4

CREATE DATABASE IF NOT EXISTS campus_market DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_general_ci;
USE campus_market;

-- 用户表
CREATE TABLE IF NOT EXISTS t_user (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名',
    password    VARCHAR(100) NOT NULL COMMENT '密码（教学示例明文，生产环境须加密）',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 商品表（实验二基础字段 + 实验五业务扩展字段）
CREATE TABLE IF NOT EXISTS t_goods (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    goods_name  VARCHAR(100) NOT NULL COMMENT '商品名称',
    price       DECIMAL(10,2) NOT NULL COMMENT '价格',
    category    VARCHAR(30)  NOT NULL COMMENT '分类',
    description VARCHAR(255) DEFAULT NULL COMMENT '描述',
    seller_id   BIGINT       NOT NULL COMMENT '发布者ID',
    status      VARCHAR(10)  NOT NULL DEFAULT 'ON_SALE' COMMENT '状态：ON_SALE在售 / SOLD已售',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 订单表
CREATE TABLE IF NOT EXISTS t_order (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    buyer_id    BIGINT       NOT NULL COMMENT '买家ID',
    goods_id    BIGINT       NOT NULL COMMENT '商品ID',
    amount      DECIMAL(10,2) NOT NULL COMMENT '成交金额',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 测试数据：2 个用户
INSERT INTO t_user(username, password) VALUES
('seller', '123456'),
('buyer',  '123456')
ON DUPLICATE KEY UPDATE username=username;

-- 测试数据：商品（seller 发布 3 件，buyer 发布 1 件）
INSERT INTO t_goods(goods_name, price, category, description, seller_id, status) VALUES
('九成新高等数学教材', 25.00, '教材', '考研old书，无笔记', 1, 'ON_SALE'),
('宿舍小台灯',        35.50, '生活用品', 'LED护眼，可充电', 1, 'ON_SALE'),
('闲置充电宝',        60.00, '数码', '10000mAh', 1, 'ON_SALE'),
('英语四级真题集',    18.00, '教材', '含2023-2025真题', 2, 'ON_SALE')
ON DUPLICATE KEY UPDATE goods_name=goods_name;

SELECT '初始化完成' AS result;
SELECT * FROM t_user;
SELECT * FROM t_goods;
