-- 创建图书表
CREATE TABLE `book` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` varchar(255) NOT NULL COMMENT '书名',
  `author` varchar(255) NOT NULL COMMENT '作者',
  `category` varchar(255) NOT NULL COMMENT '分类',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `description` text COMMENT '描述',
  `isbn` varchar(255) NOT NULL COMMENT 'ISBN',
  `publish_date` date NOT NULL COMMENT '出版日期',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_isbn` (`isbn`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';

-- 创建用户表
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(255) NOT NULL COMMENT '用户名',
  `password` varchar(255) NOT NULL COMMENT '密码',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `email` varchar(255) DEFAULT NULL COMMENT '邮箱',
  `user_type` tinyint(4) NOT NULL DEFAULT '0' COMMENT '用户类型：0-新用户，1-老会员，2-付费用户',
  `region` varchar(255) DEFAULT NULL COMMENT '地域',
  `consumption_level` int(11) NOT NULL DEFAULT '0' COMMENT '消费等级',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建用户行为表
CREATE TABLE `user_behavior` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `book_id` bigint(20) NOT NULL COMMENT '图书ID',
  `behavior_type` tinyint(4) NOT NULL COMMENT '行为类型：0-浏览，1-购买，2-收藏，3-评论',
  `behavior_value` int(11) NOT NULL DEFAULT '1' COMMENT '行为权重',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_book_id` (`book_id`),
  KEY `idx_behavior_type` (`behavior_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户行为表';

-- 创建会员权益表
CREATE TABLE `member_rights` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `region` varchar(255) DEFAULT NULL COMMENT '地域（为空表示全国）',
  `consumption_level` int(11) DEFAULT NULL COMMENT '消费等级（为空表示所有等级）',
  `user_type` tinyint(4) DEFAULT NULL COMMENT '用户类型（为空表示所有类型）',
  `discount_rate` decimal(4,2) NOT NULL DEFAULT '1.00' COMMENT '折扣率',
  `free_reading_duration` int(11) NOT NULL DEFAULT '0' COMMENT '免费阅读时长（分钟）',
  `valid_from` datetime NOT NULL COMMENT '生效时间',
  `valid_to` datetime NOT NULL COMMENT '失效时间',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_region` (`region`),
  KEY `idx_consumption_level` (`consumption_level`),
  KEY `idx_user_type` (`user_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员权益表';

-- 创建推荐效果表
CREATE TABLE `recommendation_effect` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `book_id` bigint(20) NOT NULL COMMENT '推荐图书ID',
  `recommendation_time` datetime NOT NULL COMMENT '推荐时间',
  `click_time` datetime DEFAULT NULL COMMENT '点击时间',
  `purchase_time` datetime DEFAULT NULL COMMENT '购买时间',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_book_id` (`book_id`),
  KEY `idx_recommendation_time` (`recommendation_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='推荐效果表';

-- 创建权益调整记录表
CREATE TABLE `rights_adjustment_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `adjustment_type` tinyint(4) NOT NULL COMMENT '调整类型：0-折扣调整，1-免费阅读时长调整',
  `region` varchar(255) DEFAULT NULL COMMENT '地域（为空表示全国）',
  `consumption_level` int(11) DEFAULT NULL COMMENT '消费等级（为空表示所有等级）',
  `user_type` tinyint(4) DEFAULT NULL COMMENT '用户类型（为空表示所有类型）',
  `old_value` decimal(10,2) NOT NULL COMMENT '旧值',
  `new_value` decimal(10,2) NOT NULL COMMENT '新值',
  `adjustment_time` datetime NOT NULL COMMENT '调整时间',
  `adjusted_by` varchar(255) NOT NULL COMMENT '调整人',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_adjustment_time` (`adjustment_time`),
  KEY `idx_region` (`region`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='权益调整记录表';

-- 插入初始数据
INSERT INTO `book` (`title`, `author`, `category`, `price`, `description`, `isbn`, `publish_date`) VALUES
('Java编程思想', 'Bruce Eckel', '计算机', 129.00, 'Java经典书籍', '978-7-111-21382-6', '2007-06-01'),
('深入理解Java虚拟机', '周志明', '计算机', 89.00, 'Java虚拟机权威指南', '978-7-111-37357-6', '2013-01-01'),
('Spring实战', 'Craig Walls', '计算机', 99.00, 'Spring框架实战指南', '978-7-115-36339-9', '2014-12-01'),
('MySQL必知必会', 'Ben Forta', '计算机', 49.00, 'MySQL入门经典', '978-7-115-14332-2', '2006-09-01'),
('设计模式', 'Erich Gamma', '计算机', 55.00, '设计模式经典书籍', '978-7-111-19149-6', '2007-11-01');

INSERT INTO `user` (`username`, `password`, `phone`, `email`, `user_type`, `region`, `consumption_level`) VALUES
('user1', '123456', '13800138001', 'user1@example.com', 0, '北京', 0),
('user2', '123456', '13800138002', 'user2@example.com', 1, '上海', 1000),
('user3', '123456', '13800138003', 'user3@example.com', 2, '广州', 5000),
('user4', '123456', '13800138004', 'user4@example.com', 2, '深圳', 10000),
('user5', '123456', '13800138005', 'user5@example.com', 1, '杭州', 2000);

INSERT INTO `member_rights` (`region`, `consumption_level`, `user_type`, `discount_rate`, `free_reading_duration`, `valid_from`, `valid_to`) VALUES
(NULL, NULL, 0, 1.00, 0, '2023-01-01 00:00:00', '2024-12-31 23:59:59'),
(NULL, NULL, 1, 0.90, 30, '2023-01-01 00:00:00', '2024-12-31 23:59:59'),
(NULL, NULL, 2, 0.80, 60, '2023-01-01 00:00:00', '2024-12-31 23:59:59'),
('北京', NULL, 2, 0.75, 90, '2023-01-01 00:00:00', '2024-12-31 23:59:59'),
('上海', NULL, 2, 0.75, 90, '2023-01-01 00:00:00', '2024-12-31 23:59:59'),
(NULL, 5000, NULL, 0.70, 120, '2023-01-01 00:00:00', '2024-12-31 23:59:59');