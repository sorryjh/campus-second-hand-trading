/*
 Navicat Premium Dump SQL

 Source Server         : txzbmysql
 Source Server Type    : MySQL
 Source Server Version : 80046 (8.0.46)
 Source Host           : 39.104.19.172:3306
 Source Schema         : campus_trade

 Target Server Type    : MySQL
 Target Server Version : 80046 (8.0.46)
 File Encoding         : 65001

 Date: 08/05/2026 22:12:49
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '轮播图标题',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '轮播图图片',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '跳转链接',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050111551997562882 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '轮播图表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (1, '校园二手交易平台', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21XKlqfGnwsawnv5krK0HMqNACaoxtK44mqo6ibWdWPcjBmCHG8IibicLCqQ/640?wx_fmt=png&from=appmsg', '/', 1, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `banner` VALUES (2, '新学期新气象', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7jjJL7S00C8luGVBhR4PtZ1KlpfxWj6q2DpbmU7WDQfoibIzPYuWCYSmu5K0IDUOz9jS2bTkYREZA/640?wx_fmt=png&from=appmsg', '/', 2, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `banner` VALUES (3, '毕业季大促销', 'https://mmbiz.qpic.cn/mmbiz_jpg/6KiaYvZaKKY7jjJL7S00C8luGVBhR4PtZlDJ8cmtOxzpyZIXl7cPjib3Cn6wdHBjMibrytdTzmCqISI8nvn0m5oug/640?wx_fmt=jpeg&from=appmsg', '/', 3, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `banner` VALUES (2050111551997562881, '校园广场', 'https://placehold.co/750x360/1E88E5/ffffff?text=%E6%A0%A1%E5%9B%AD%E5%B9%BF%E5%9C%BA', '/test', 4, 0, '2026-05-01 15:14:17', '2026-05-03 10:40:04');

-- ----------------------------
-- Table structure for category
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`  (
  `id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类ID（字符串）',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `icon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类图标',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品分类表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of category
-- ----------------------------
INSERT INTO `category` VALUES ('beauty', '美妆护肤', 'https://img95.699pic.com/photo/40243/6811.jpg_wh860.jpg', 5, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('books', '图书文具', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21Xq9dorsBBQ0q9LhpUzwzUHzx5doeqGPqDG6mQk7OHAhBiaAqKHwY5F5A/640?wx_fmt=png&from=appmsg', 2, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('clothes', '服饰鞋包', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21X3zGticlKaQU5v496ia2e5QsU3cJ9NUz86SXb3wqicey78GpubcUjP8K9w/640?wx_fmt=png&from=appmsg', 3, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('electronics', '数码产品', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21XGbibKYiaoXaYyHXDRRgBvibaOAye8dvjbOIdibEC7AVOCzZAC0criahhotQ/640?wx_fmt=png&from=appmsg', 1, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('free', '免费赠送', 'https://bpic.588ku.com/art_origin_min_pic/21/12/07/14ada5c63898b331fa741bba712cdf71.jpg', 9, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('furniture', '家居日用', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21Xp0riboqNcpbwkJStafG661d2fggaDgxSyicjc5dzXjXskKQ3nMjBVbng/640?wx_fmt=png&from=appmsg', 6, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('gameaccounts', '游戏账号', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY6SNSNfExMdqEcbSPyY5NxVKbQr3ibhjnUQH4xZ5bV9YEKVKzqYHFCoXwvttBnHvV4cu8sTM8zJHjA/640?wx_fmt=png&from=appmsg', 7, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('other', '其他物品', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21XAQjfANcvaziczez5PHmm7zVfC1UsiaoiczUQZ2Wn45qsZ1bAgvw1fDtEA/640?wx_fmt=png&from=appmsg', 8, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('sports', '运动户外', 'https://mmbiz.qpic.cn/mmbiz_png/6KiaYvZaKKY7vfEprVGQiaZjHwwdLHia21XL0KWJic006ribdFpPs9MC7khl5WOiaACQZPezHNeJjq0Z9BLsz5V55WIw/640?wx_fmt=png&from=appmsg', 4, 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `category` VALUES ('test_cat', '????', 'https://example.com/icon.jpg', 10, 0, '2026-05-01 15:14:17', '2026-05-01 15:14:51');

-- ----------------------------
-- Table structure for collect
-- ----------------------------
DROP TABLE IF EXISTS `collect`;
CREATE TABLE `collect`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `post_id` bigint NULL DEFAULT NULL COMMENT '帖子ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_goods`(`user_id` ASC, `goods_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE,
  INDEX `idx_post_id`(`post_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '收藏表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of collect
-- ----------------------------

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_goods_id`(`goods_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050111552286969859 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品评论表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (2050111552286969858, 2038477520131170305, 1, '????', 1, '2026-05-01 15:14:17');

-- ----------------------------
-- Table structure for conversation
-- ----------------------------
DROP TABLE IF EXISTS `conversation`;
CREATE TABLE `conversation`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user1_id` bigint NOT NULL COMMENT '用户1 ID',
  `user2_id` bigint NOT NULL COMMENT '用户2 ID',
  `goods_id` bigint NULL DEFAULT NULL COMMENT '关联商品ID',
  `last_message` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '最后一条消息内容',
  `last_time` datetime NULL DEFAULT NULL COMMENT '最后消息时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_users`(`user1_id` ASC, `user2_id` ASC) USING BTREE,
  INDEX `idx_user1`(`user1_id` ASC) USING BTREE,
  INDEX `idx_user2`(`user2_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050819562223960067 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '会话表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of conversation
-- ----------------------------
INSERT INTO `conversation` VALUES (2050431574557421569, 2038256744585089025, 1, 2038477520131170300, '你手机p', '2026-05-02 12:35:06', '2026-05-02 12:25:57');
INSERT INTO `conversation` VALUES (2050780183388614658, 1005, 2050458588781395969, 2050750607543246800, '你好', '2026-05-03 11:31:12', '2026-05-03 11:31:12');
INSERT INTO `conversation` VALUES (2050819562223960066, 1008, 2050819104533118978, 2050750607543246800, '你好', '2026-05-03 14:07:41', '2026-05-03 14:07:40');

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `price` double NOT NULL COMMENT '商品价格',
  `product_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '商品描述',
  `trade_method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '交易方式',
  `contact_info` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系方式',
  `item_condition` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '成色',
  `category_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类ID',
  `user_id` bigint NOT NULL COMMENT '发布用户ID',
  `school_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学校ID',
  `images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '商品图片，多个图片用逗号分隔',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览次数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category_id`(`category_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_school_id`(`school_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2052751623822008322 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of goods
-- ----------------------------
INSERT INTO `goods` VALUES (2038109736985538562, '你好', 123, '刚买的', '面交', '123123123', '全新', 'electronics', 1, 'hbeu', 'https://placehold.co/400x400?text=Image1', 0, 0, '2026-03-29 12:23:22', '2026-05-02 15:13:28');
INSERT INTO `goods` VALUES (2038189130663878658, '网线', 13, '好的', '面交', '123131313131', '全新', 'electronics', 1, 'hbeu', 'https://placehold.co/400x400?text=Image1', 0, 3, '2026-03-29 17:38:51', '2026-05-02 15:13:29');
INSERT INTO `goods` VALUES (2038202474544361474, '666', 1, '123', '面交', '123123123', '123', 'electronics', 1, 'hbeu', 'http://localhost:8080/upload/images/goods/2026/03/29/d50bb10c-28a7-4fe8-bcdd-f4a5ced71ffd.jpg', 0, 32, '2026-03-29 18:31:52', '2026-05-03 10:22:35');
INSERT INTO `goods` VALUES (2038477520131170305, '12314', 131, 'asd', 'asd', '123123123123', '9.9成新', 'books', 1, 'hbeu', 'http://localhost:8080/upload/images/goods/2026/03/30/3ba70287-a322-4e52-a0d6-048e8409089b.jpg', 0, 20, '2026-03-30 12:44:48', '2026-05-03 10:22:37');
INSERT INTO `goods` VALUES (2050750607543246849, '网线', 10, '1.5米六列网线', '面交', '12313131234', '全新', 'electronics', 1, 'hbeu', 'http://localhost:8080//upload/images/goods/2026/05/03/929bc48e-e23d-40b9-b31d-f4701ead111c.jpg', 0, 4, '2026-05-03 09:33:40', '2026-05-03 10:22:38');
INSERT INTO `goods` VALUES (2050750607543246886, 'iPhone 14 Pro 256G 暗紫色', 5800, '去年9月份购入，自用机，无磕碰无维修，电池健康度92%，配件齐全带原装盒。', '当面交易', '微信：iphone_deal', '95新', 'electronics', 1001, 'hbeu', 'https://picsum.photos/seed/iphone14/400/400', 1, 156, '2026-04-20 10:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246887, 'iPad Air5 64G WiFi版 星光色', 3200, '买来记笔记用的，配了Apple Pencil二代，屏幕贴膜无划痕，续航正常。', '当面交易', 'QQ：123456789', '95新', 'electronics', 1002, 'hbeu', 'https://picsum.photos/seed/ipadair/400/400', 1, 89, '2026-04-21 14:20:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246888, '索尼WH-1000XM5降噪耳机', 1500, '用了半年，降噪效果很好，适合图书馆学习，附赠收纳盒。', '当面交易', '微信：sony_headphone', '9成新', 'electronics', 1003, 'ezzy', 'https://picsum.photos/seed/sonyxm5/400/400', 1, 68, '2026-04-22 09:15:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246889, '小米14 Ultra 16+512G', 4200, '徕卡镜头拍照很顶，因为换了手机所以出，屏幕完美无痕。', '当面交易', '微信：mi14ultra', '95新', 'electronics', 1004, 'ezzy', 'https://picsum.photos/seed/mi14ultra/400/400', 1, 113, '2026-04-22 16:45:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246890, '罗技G502鼠标 + G512键盘', 350, '毕业清仓，鼠标键盘打包出，手感都很好。', '当面交易', 'QQ：987654321', '8成新', 'electronics', 1005, 'ezsy', 'https://picsum.photos/seed/logitech502/400/400', 1, 50, '2026-04-23 11:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246891, '高等数学同济第七版上下册', 25, '考完高数了，课本没什么笔记，保存完好。', '当面交易', '微信：math_books', '9成新', 'books', 1001, 'hbeu', 'https://picsum.photos/seed/gaoshu7/400/400', 1, 78, '2026-04-19 08:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246892, '考研英语真题黄皮书 2020-2025', 45, '考研上岸了，全套真题解析，阅读理解有少量铅笔标注。', '当面交易', '微信：kaoyan_books', '85新', 'books', 1006, 'ezsy', 'https://picsum.photos/seed/kaoyaneng/400/400', 1, 204, '2026-04-20 13:45:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246893, '大学物理实验教材 + 实验报告模板', 15, '包含完整实验报告模板，可以直接抄。', '当面交易', 'QQ：111222333', '9成新', 'books', 1002, 'hbeu', 'https://picsum.photos/seed/wuli/400/400', 1, 56, '2026-04-21 10:20:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246894, 'C语言程序设计（谭浩强第五版）', 10, '计算机专业教材，有少量笔记，附赠配套习题解答。', '当面交易', '微信：c_program', '8成新', 'books', 1007, 'ezzy2', 'https://picsum.photos/seed/cprogram/400/400', 1, 34, '2026-04-22 15:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246895, '四级词汇闪过 + 真题卷', 30, '四级已过，书保存很好，词汇书有重点标记。', '当面交易', 'QQ：444555666', '9成新', 'books', 1008, 'ezzy2', 'https://picsum.photos/seed/cet4/400/400', 1, 90, '2026-04-23 09:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246896, 'Nike Air Force 1 白色 42码', 350, '穿了几次，鞋底有轻微磨损，鞋面干净。', '当面交易', '微信：nike_shoes', '9成新', 'clothes', 1003, 'ezzy', 'https://picsum.photos/seed/nikeaf1/400/400', 1, 92, '2026-04-18 14:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246897, '优衣库薄款羽绒服 L码 黑色', 200, '去年冬天买的，穿了不到10次，洗过一次，保暖效果好。', '当面交易', '微信：uniqlo_coat', '95新', 'clothes', 1004, 'ezzy', 'https://picsum.photos/seed/uniqlo/400/400', 1, 67, '2026-04-19 11:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246898, '新百伦574经典款 39码 灰色', 280, '基本没穿过，买小了，放着可惜。', '当面交易', 'QQ：777888999', '99新', 'clothes', 1006, 'ezsy', 'https://picsum.photos/seed/nb574/400/400', 1, 45, '2026-04-20 16:20:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246899, '北面冲锋衣 M码 蓝色', 800, '户外社团买的，只穿过两次去爬山，防风防水效果好。', '当面交易', '微信：northface_m', '95新', 'clothes', 1001, 'hbeu', 'https://picsum.photos/seed/northface/400/400', 1, 78, '2026-04-21 10:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246900, '李宁运动双肩包 黑色', 120, '书包容量大，适合上课背，有电脑隔层。', '当面交易', '微信：bag_li', '9成新', 'clothes', 1005, 'ezsy', 'https://picsum.photos/seed/bag/400/400', 1, 33, '2026-04-22 08:45:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246901, '迪卡侬跑步机 折叠款', 800, '宿舍放不下了，原价1600买的，功能正常。', '当面交易', '微信：decathlon_run', '8成新', 'sports', 1002, 'hbeu', 'https://picsum.photos/seed/treadmill/400/400', 1, 156, '2026-04-17 09:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246902, '瑜伽垫 + 瑜伽球 + 拉力带套装', 80, '买来减肥用的，坚持了一个月放弃了...', '当面交易', '微信：yoga_set', '9成新', 'sports', 1004, 'ezzy', 'https://picsum.photos/seed/yoga/400/400', 1, 67, '2026-04-18 14:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246903, '斯蒂卡乒乓球拍 横拍', 200, '打了半年，胶皮可以换，底板很好。', '当面交易', 'QQ：333222111', '85新', 'sports', 1007, 'ezzy2', 'https://picsum.photos/seed/pingpong/400/400', 1, 45, '2026-04-19 16:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246904, '捷安特山地车 27速', 600, '骑了一年，保养良好，适合校园骑行。', '当面交易', '微信：giant_bike', '8成新', 'sports', 1008, 'ezzy2', 'https://picsum.photos/seed/bike/400/400', 1, 189, '2026-04-20 10:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246905, '哑铃套装 20kg 可调节', 150, '健身器材，包含两个哑铃杆和多组重量片。', '当面交易', '微信：dumbbell_fit', '9成新', 'sports', 1005, 'ezsy', 'https://picsum.photos/seed/dumbbell/400/400', 1, 56, '2026-04-21 13:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246906, 'SK-II神仙水 230ml 全新未拆', 850, '朋友送的，家里已经有了，全新未开封。', '当面交易', '微信：skii_new', '全新', 'beauty', 1006, 'ezsy', 'https://picsum.photos/seed/skii/400/400', 1, 234, '2026-04-18 11:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246907, 'MAC子弹头口红 三支装', 180, '色号分别是Chili、Ruby Woo、Velvet Teddy，用过几次不喜欢颜色。', '当面交易', 'QQ：555444333', '9成新', 'beauty', 1001, 'hbeu', 'https://picsum.photos/seed/mac/400/400', 1, 123, '2026-04-19 15:20:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246908, '雅诗兰黛小棕瓶精华 50ml', 450, '买多了用不完，保质期到2027年。', '当面交易', '微信：estee_lauder', '全新', 'beauty', 1003, 'ezzy', 'https://picsum.photos/seed/estee/400/400', 1, 89, '2026-04-20 09:45:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246909, '小米台灯Pro 护眼灯', 120, '用了一个学期，灯光柔和不刺眼，有调光功能。', '当面交易', '微信：mi_lamp', '9成新', 'furniture', 1002, 'hbeu', 'https://picsum.photos/seed/lamp/400/400', 1, 67, '2026-04-18 10:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246910, '床上四件套 纯棉 1.5m', 80, '洗过几次，没有褪色起球，适合宿舍床。', '当面交易', 'QQ：666555444', '85新', 'furniture', 1004, 'ezzy', 'https://picsum.photos/seed/bedding/400/400', 1, 45, '2026-04-19 14:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246911, '美的电热水壶 1.5L', 40, '毕业清仓，功能正常，内胆干净。', '当面交易', '微信：midea_kettle', '8成新', 'furniture', 1007, 'ezzy2', 'https://picsum.photos/seed/kettle/400/400', 1, 34, '2026-04-20 11:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246912, '宿舍小冰箱 单门 45L', 300, '夏天必备，制冷效果好，噪音小。', '当面交易', '微信：mini_fridge', '8成新', 'furniture', 1008, 'ezzy2', 'https://picsum.photos/seed/fridge/400/400', 1, 178, '2026-04-21 16:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246913, '原神55级满命雷神号', 500, '五星角色有雷神、钟离、纳西妲、芙宁娜，深渊能满星。', '线上交易', '微信：genshin_acc', '成品号', 'gameaccounts', 1005, 'ezsy', 'https://picsum.photos/seed/genshin/400/400', 1, 345, '2026-04-17 20:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246914, '王者荣耀V8账号 全皮肤', 1200, '赛季王者，英雄全有，限定皮肤20多个。', '线上交易', 'QQ：888777666', '成品号', 'gameaccounts', 1003, 'ezzy', 'https://picsum.photos/seed/wangzhe/400/400', 1, 234, '2026-04-18 22:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246915, 'Steam账号 200+游戏', 800, '包含GTA5、赛博朋克2077、艾尔登法环等大作。', '线上交易', '微信：steam_games', '成品号', 'gameaccounts', 1006, 'ezsy', 'https://picsum.photos/seed/steam/400/400', 1, 167, '2026-04-19 21:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246916, '免费送：大学英语课本全套', 0, '大一到大四英语课本，有少量笔记，免费送有缘人。', '当面交易', '微信：free_books', '8成新', 'free', 1001, 'hbeu', 'https://picsum.photos/seed/engbooks/400/400', 1, 456, '2026-04-20 08:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246917, '免费送：宿舍收纳盒套装', 0, '毕业了用不到了，5个收纳盒打包送。', '当面交易', '微信：free_box', '9成新', 'free', 1004, 'ezzy', 'https://picsum.photos/seed/box/400/400', 1, 234, '2026-04-21 09:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246918, '免费送：考研资料全套', 0, '考研上岸，政治英语数学全套资料免费送。', '当面交易', 'QQ：999888777', '8成新', 'free', 1008, 'ezzy2', 'https://picsum.photos/seed/kaoyan/400/400', 1, 567, '2026-04-22 10:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246919, '小米充电宝 20000mAh', 60, '大容量充电宝，支持快充，外观有轻微划痕。', '当面交易', '微信：mi_power', '85新', 'other', 1002, 'hbeu', 'https://picsum.photos/seed/powerbank/400/400', 1, 78, '2026-04-18 13:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246920, '富士拍立得 mini12 白色', 350, '买了没用几次，附赠相纸20张。', '当面交易', '微信：fuji_instant', '95新', 'other', 1005, 'ezsy', 'https://picsum.photos/seed/instant/400/400', 1, 123, '2026-04-19 16:30:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050750607543246921, '得力打印机 A4无线打印', 250, '期末打印资料神器，支持手机直连。', '当面交易', 'QQ：111333555', '9成新', 'other', 1007, 'ezzy2', 'https://picsum.photos/seed/printer/400/400', 1, 89, '2026-04-20 14:00:00', '2026-05-03 11:54:47');
INSERT INTO `goods` VALUES (2050787664365879298, '网线', 15, '1.5米 六类网线', '面交', '1231231231', '全新', 'electronics', 1, 'ezsy', 'http://localhost:9000/campus-second-hand-trading/images/goods/2026/05/03/ba906395-d603-463d-a9a1-5a77ec716f30.jpg,http://localhost:9000/campus-second-hand-trading/images/goods/2026/05/03/d8550f4a-11ed-4651-ab3e-c8033aeb0588.jpg', 1, 8, '2026-05-03 12:00:55', '2026-05-03 12:04:59');
INSERT INTO `goods` VALUES (2050795290193592322, '二手可乐', 4, '你喝过百事可乐吗？a', '邮寄', '1231231123', '9.9成新', 'furniture', 2050458588781395969, 'ezsy', 'http://localhost:9000/campus-second-hand-trading/images/goods/2026/05/03/eaa1f7fe-6bdf-47f1-8a35-fea87554dc0f.png', 1, 6, '2026-05-03 12:31:13', '2026-05-08 12:41:37');
INSERT INTO `goods` VALUES (2052751623822008321, '二手草莓', 0.01, '免费送', '面交', '13113131234', '9.9成新', 'furniture', 2050819104533118978, 'hbeu', 'https://preschool-moving-doorman.ngrok-free.dev/api/file/images/goods/2026/05/08/546eced7-1ab9-4b41-9212-8fcfa04915d4.jpg', 1, 3, '2026-05-08 14:05:00', '2026-05-08 14:05:00');

-- ----------------------------
-- Table structure for message
-- ----------------------------
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `conversation_id` bigint NOT NULL COMMENT '会话ID',
  `sender_id` bigint NOT NULL COMMENT '发送者ID',
  `receiver_id` bigint NOT NULL COMMENT '接收者ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '消息内容',
  `type` int NULL DEFAULT 0 COMMENT '消息类型：0文本，1图片',
  `is_read` int NULL DEFAULT 0 COMMENT '是否已读：0未读，1已读',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_conversation`(`conversation_id` ASC) USING BTREE,
  INDEX `idx_sender`(`sender_id` ASC) USING BTREE,
  INDEX `idx_receiver`(`receiver_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050819562492395523 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '消息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of message
-- ----------------------------
INSERT INTO `message` VALUES (2050431574632919041, 2050431574557421569, 2038256744585089025, 1, 'qwe', 0, 0, '2026-05-02 12:25:57');
INSERT INTO `message` VALUES (2050433874969165826, 2050431574557421569, 2038256744585089025, 1, '你手机p', 0, 0, '2026-05-02 12:35:05');
INSERT INTO `message` VALUES (2050780183422169090, 2050780183388614658, 2050458588781395969, 1005, '你好', 0, 0, '2026-05-03 11:31:12');
INSERT INTO `message` VALUES (2050819562492395522, 2050819562223960066, 2050819104533118978, 1008, '你好', 0, 0, '2026-05-03 14:07:40');

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '订单号',
  `goods_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  `goods_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品名称',
  `goods_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品图片',
  `buyer_id` bigint NULL DEFAULT NULL COMMENT '买家ID',
  `buyer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '买家名称',
  `seller_id` bigint NULL DEFAULT NULL COMMENT '卖家ID',
  `seller_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '卖家名称',
  `price` double NULL DEFAULT 0 COMMENT '成交价格',
  `status` int NULL DEFAULT 0 COMMENT '状态：0待付款，1待发货，2已完成，3已取消',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `contact_info` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系方式',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_no`(`order_no` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (1, 'ORD202604200001', 1, 'iPhone 14 Pro 256G 暗紫色', 'https://picsum.photos/seed/iphone14/400/400', 1003, '王五', 1001, '张三', 5600, 2, '当面验货交易', '微信：iphone_deal', '2026-04-20 15:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (2, 'ORD202604210001', 6, '高等数学同济第七版上下册', 'https://picsum.photos/seed/gaoshu7/400/400', 1004, '赵六', 1001, '张三', 25, 2, '在图书馆一楼交易', '微信：math_books', '2026-04-21 09:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (3, 'ORD202604210002', 11, 'Nike Air Force 1 白色 42码', 'https://picsum.photos/seed/nikeaf1/400/400', 1001, '张三', 1003, '王五', 340, 2, '试穿合适后付款', '微信：nike_shoes', '2026-04-21 16:20:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (4, 'ORD202604220001', 2, 'iPad Air5 64G WiFi版 星光色', 'https://picsum.photos/seed/ipadair/400/400', 1006, '周八', 1002, '李四', 3100, 1, '含Apple Pencil', 'QQ：123456789', '2026-04-22 10:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (5, 'ORD202604220002', 16, '迪卡侬跑步机 折叠款', 'https://picsum.photos/seed/treadmill/400/400', 1005, '孙七', 1002, '李四', 750, 2, '自提', '微信：decathlon_run', '2026-04-22 14:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (6, 'ORD202604220003', 22, 'SK-II神仙水 230ml 全新未拆', 'https://picsum.photos/seed/skii/400/400', 1001, '张三', 1006, '周八', 830, 1, '全新带包装', '微信：skii_new', '2026-04-22 18:45:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (7, 'ORD202604230001', 3, '索尼WH-1000XM5降噪耳机', 'https://picsum.photos/seed/sonyxm5/400/400', 1007, '吴九', 1003, '王五', 1450, 0, '待付款', '微信：sony_headphone', '2026-04-23 08:15:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (8, 'ORD202604230002', 27, '原神55级满命雷神号', 'https://picsum.photos/seed/genshin/400/400', 1008, '郑十', 1005, '孙七', 480, 2, '线上交易完成', '微信：genshin_acc', '2026-04-23 10:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (9, 'ORD202604230003', 7, '考研英语真题黄皮书 2020-2025', 'https://picsum.photos/seed/kaoyaneng/400/400', 1002, '李四', 1006, '周八', 42, 2, '食堂门口交易', '微信：kaoyan_books', '2026-04-23 12:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (10, 'ORD202604230004', 35, '得力打印机 A4无线打印', 'https://picsum.photos/seed/printer/400/400', 1003, '王五', 1007, '吴九', 240, 0, '待确认付款', 'QQ：111333555', '2026-04-23 14:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (11, 'ORD202604230005', 4, '小米14 Ultra 16+512G', 'https://picsum.photos/seed/mi14ultra/400/400', 1005, '孙七', 1004, '赵六', 4000, 1, '验机后发货', '微信：mi14ultra', '2026-04-23 15:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (12, 'ORD202604230006', 9, 'C语言程序设计（谭浩强第五版）', 'https://picsum.photos/seed/cprogram/400/400', 1001, '张三', 1007, '吴九', 10, 2, '已交易', '微信：c_program', '2026-04-23 16:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (13, 'ORD202604230007', 19, '捷安特山地车 27速', 'https://picsum.photos/seed/bike/400/400', 1004, '赵六', 1008, '郑十', 550, 3, '买家取消', '微信：giant_bike', '2026-04-23 17:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (14, 'ORD202604230008', 24, '小米台灯Pro 护眼灯', 'https://picsum.photos/seed/lamp/400/400', 1006, '周八', 1002, '李四', 110, 2, '当面交易', '微信：mi_lamp', '2026-04-23 18:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (15, 'ORD202604230009', 28, '王者荣耀V8账号 全皮肤', 'https://picsum.photos/seed/wangzhe/400/400', 1007, '吴九', 1003, '王五', 1150, 1, '已发货待确认', 'QQ：888777666', '2026-04-23 19:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (16, 'ORD202604230010', 31, '免费送：大学英语课本全套', 'https://picsum.photos/seed/engbooks/400/400', 1008, '郑十', 1001, '张三', 0, 2, '免费赠送', '微信：free_books', '2026-04-23 20:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (17, 'ORD202604240001', 5, '罗技G502鼠标 + G512键盘', 'https://picsum.photos/seed/logitech502/400/400', 1002, '李四', 1005, '孙七', 330, 0, '待付款', 'QQ：987654321', '2026-04-24 09:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (18, 'ORD202604240002', 13, '北面冲锋衣 M码 蓝色', 'https://picsum.photos/seed/northface/400/400', 1003, '王五', 1001, '张三', 780, 1, '试穿后付款', '微信：northface_m', '2026-04-24 11:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (19, 'ORD202604240003', 33, '小米充电宝 20000mAh', 'https://picsum.photos/seed/powerbank/400/400', 1004, '赵六', 1002, '李四', 55, 2, '已完成', '微信：mi_power', '2026-04-24 14:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (20, 'ORD202604240004', 29, 'Steam账号 200+游戏', 'https://picsum.photos/seed/steam/400/400', 1001, '张三', 1006, '周八', 750, 2, '账号已交接', '微信：steam_games', '2026-04-24 16:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (21, 'ORD202604240005', 14, '新百伦574经典款 39码 灰色', 'https://picsum.photos/seed/nb574/400/400', 1006, '周八', 1006, '周八', 270, 3, '买家取消订单', 'QQ：777888999', '2026-04-24 18:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (22, 'ORD202604250001', 21, 'MAC子弹头口红 三支装', 'https://picsum.photos/seed/mac/400/400', 1005, '孙七', 1001, '张三', 175, 2, '已交易完成', 'QQ：555444333', '2026-04-25 10:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (23, 'ORD202604250002', 34, '富士拍立得 mini12 白色', 'https://picsum.photos/seed/instant/400/400', 1007, '吴九', 1005, '孙七', 340, 1, '待发货', '微信：fuji_instant', '2026-04-25 13:30:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (24, 'ORD202604250003', 10, '四级词汇闪过 + 真题卷', 'https://picsum.photos/seed/cet4/400/400', 1003, '王五', 1008, '郑十', 28, 2, '已交易', 'QQ：444555666', '2026-04-25 15:00:00', '2026-05-03 13:55:05');
INSERT INTO `orders` VALUES (25, 'ORD202604250004', 17, '瑜伽垫 + 瑜伽球 + 拉力带套装', 'https://picsum.photos/seed/yoga/400/400', 1008, '郑十', 1004, '赵六', 75, 2, '当面验货', '微信：yoga_set', '2026-04-25 17:30:00', '2026-05-03 13:55:05');

-- ----------------------------
-- Table structure for points_log
-- ----------------------------
DROP TABLE IF EXISTS `points_log`;
CREATE TABLE `points_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `points` int NOT NULL COMMENT '积分变动（正数增加，负数减少）',
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '类型：signin签到，exchange兑换，discount抵扣',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '描述',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2052631272735760387 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '积分流水表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of points_log
-- ----------------------------
INSERT INTO `points_log` VALUES (2038479603383209986, 2038256744585089025, 10, 'signin', '签到奖励', '2026-03-30 12:53:05');
INSERT INTO `points_log` VALUES (2050413938666729473, 1, 10, 'signin', '签到奖励', '2026-05-02 11:15:52');
INSERT INTO `points_log` VALUES (2050458628866359299, 2050458588781395969, 10, 'signin', '签到奖励', '2026-05-02 14:13:27');
INSERT INTO `points_log` VALUES (2050750334145929217, 2050458588781395969, 10, 'signin', '签到奖励(连续2天)', '2026-05-03 09:32:35');
INSERT INTO `points_log` VALUES (2050819420037054465, 2050819104533118978, 10, 'signin', '签到奖励', '2026-05-03 14:07:06');
INSERT INTO `points_log` VALUES (2052631272735760386, 2050819104533118978, 10, 'signin', '签到奖励', '2026-05-08 06:06:46');

-- ----------------------------
-- Table structure for post
-- ----------------------------
DROP TABLE IF EXISTS `post`;
CREATE TABLE `post`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '帖子内容',
  `type` int NOT NULL COMMENT '帖子类型：1失物招领，2寻物启事，3表白墙，4兼职信息，5校园活动，6其他',
  `user_id` bigint NOT NULL COMMENT '发布用户ID',
  `school_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学校ID',
  `images` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '帖子图片，多个图片用逗号分隔',
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '位置名称',
  `latitude` double NULL DEFAULT NULL COMMENT '纬度',
  `longitude` double NULL DEFAULT NULL COMMENT '经度',
  `audit_status` int NULL DEFAULT 0 COMMENT '审核状态：0待审核，1已通过，2已拒绝',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览次数',
  `comment_count` int NULL DEFAULT 0 COMMENT '评论次数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_type`(`type` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_school_id`(`school_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050470226393739310 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '帖子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of post
-- ----------------------------
INSERT INTO `post` VALUES (2050111441230188545, '????', '??????', 1, 1, 'hbeu', NULL, NULL, NULL, NULL, 0, 0, 0, 0, '2026-05-01 15:13:51', '2026-05-01 15:14:51');
INSERT INTO `post` VALUES (2050458929698619394, '鄂尔多斯-包头', '车找人  周六下午', 5, 2050458588781395969, 'ezsy', '', NULL, NULL, NULL, 0, 0, 0, 0, '2026-05-02 14:14:39', '2026-05-02 14:14:39');
INSERT INTO `post` VALUES (2050462043042418690, '鄂尔多斯-包头', '车找人 周六下午', 5, 2050458588781395969, 'ezsy', '', NULL, NULL, NULL, 0, 0, 0, 0, '2026-05-02 14:27:01', '2026-05-02 14:27:01');
INSERT INTO `post` VALUES (2050470226393739265, '鄂尔多斯-包头', '车接车送 车找人 周六下午', 5, 2050458588781395969, 'ezsy', '', NULL, NULL, NULL, 1, 1, 11, 2, '2026-05-02 14:59:32', '2026-05-02 14:59:32');
INSERT INTO `post` VALUES (2050470226393739266, '捡到一个AirPods Pro充电仓', '今天下午在图书馆三楼捡到一个AirPods Pro充电仓，白色的，没有耳机在里面。放在图书馆一楼失物招领处了，失主看到可以去认领。', 1, 1001, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 235, 5, '2026-04-23 14:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739267, '食堂捡到学生卡', '中午在二食堂捡到一张学生卡，名字叫\"刘小明\"，计算机学院的。已经交给食堂阿姨了，去一楼窗口找阿姨领取。', 1, 1003, 'ezzy', NULL, NULL, NULL, NULL, 0, 1, 189, 3, '2026-04-22 12:15:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739268, '操场捡到一把雨伞', '昨晚下雨在操场看台下面捡到一把黑色折叠伞，品牌是天堂的。有认识的帮忙转告一下，放在体育馆门口的伞架上了。', 1, 1005, 'ezsy', NULL, NULL, NULL, NULL, 0, 1, 67, 1, '2026-04-21 08:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739269, '图书馆偶遇心动女生', '今天下午在图书馆五楼自习，对面坐了一个穿白色卫衣扎马尾的女生，一直在看高数，认真的样子好好看。鼓起勇气想搭讪但是她收拾东西走了，有没有人认识她呀？', 3, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 568, 12, '2026-04-23 18:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739270, '想认识经常在操场跑步的那个男生', '每天晚上八点左右在操场跑步的那个男生，穿着蓝色Nike运动鞋，跑得很快。想认识一下，有女朋友吗？', 3, 1006, 'ezsy', NULL, NULL, NULL, NULL, 0, 1, 456, 8, '2026-04-22 21:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739271, '感谢昨天帮我修电脑的学长', '昨天电脑突然蓝屏了，在群里求助，一个学长主动来帮我重装了系统，忙了两个多小时。学长人真的很好，虽然不知道你的名字，但是真的很感谢你！', 3, 1004, 'ezzy', NULL, NULL, NULL, NULL, 0, 1, 345, 6, '2026-04-21 20:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739272, '招校园外卖骑手 时间自由', '校内外卖平台招骑手，按单结算，每单3-5元，高峰期单量多。时间自由安排，不影响上课。有电动车优先，没车的可以租。联系方式：微信campus_delivery', 4, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 890, 15, '2026-04-23 09:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739273, '周末家教招聘 数学物理', '培训机构招周末家教老师，教高中数学或物理，时薪80-120元。要求本科在读，有耐心。地点在市区，可以报销公交费。', 4, 1001, 'hbeu', NULL, NULL, NULL, NULL, 0, 1, 678, 9, '2026-04-22 10:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739274, '食堂招兼职打饭阿姨', '二食堂窗口招兼职，中午11点到1点，晚上5点到7点，每小时15元，包饭。能长期做的优先。', 4, 1003, 'ezzy', NULL, NULL, NULL, NULL, 0, 1, 456, 7, '2026-04-21 11:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739275, '摄影协会招新啦！', '新学期摄影协会开始招新了！我们有专业的摄影设备可以借用，每周有摄影课程和外拍活动。不管你是小白还是大佬，只要你热爱摄影，都欢迎加入！本周六下午2点在学生活动中心有招新宣讲会。', 5, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 345, 5, '2026-04-23 12:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739276, '篮球社招新 男女不限', '篮球社开始招新了！我们每周三和周六下午有训练，还会组织校内联赛。男女不限，只要热爱篮球就行。这周五下午在体育馆集合，记得穿运动装备。', 5, 1004, 'ezzy', NULL, NULL, NULL, NULL, 0, 1, 234, 4, '2026-04-22 15:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739277, '编程爱好者协会招新', '计协招新！我们有ACM竞赛队、Web开发组、AI研究组。定期举办Hackathon和技术分享会。不管你是什么专业，只要对编程感兴趣都可以加入。', 5, 1008, 'ezzy2', NULL, NULL, NULL, NULL, 0, 1, 567, 8, '2026-04-21 14:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739278, '五一拼车回呼和浩特', '五一放假想拼车回呼和浩特，4月30号下午出发，可以坐3个人。油费AA，大概每人50块。有行李的提前说一声，后备箱空间够。', 6, 1005, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 235, 6, '2026-04-23 16:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739279, '端午拼车去包头', '端午节想回包头，6月7号早上出发，找2-3个人拼车。走高速大概3小时，费用AA。司机是我，驾龄5年，安全放心。', 6, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 0, 1, 189, 3, '2026-04-22 17:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739280, '转租：学校附近一居室', '因为实习要搬走，转租学校东门附近的一居室，月租800，水电自理。房间很干净，有独立卫生间，可以做饭。租期到8月底，可以续租。', 7, 1006, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 345, 4, '2026-04-23 11:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739281, '求租：学校附近两居室', '和室友想在学校附近租个两居室，预算1500以内，要有空调和洗衣机。最好离学校近，步行10分钟以内。有房源的请联系我。', 7, 1001, 'hbeu', NULL, NULL, NULL, NULL, 0, 1, 234, 2, '2026-04-22 09:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739282, '找考研搭子 互相监督', '准备考2027年研究生，目标是985计算机专业。找一个一起学习的搭子，可以互相监督打卡、分享资料、讨论问题。每天去图书馆自习，希望能坚持到考研结束。', 8, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 456, 10, '2026-04-23 07:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739283, '四级备考小组招人', '组了一个四级备考小组，目前有5个人，每天在群里打卡背单词、做真题。目标是6月份一次过！想加入的私信我。', 8, 1004, 'ezzy', NULL, NULL, NULL, NULL, 0, 1, 345, 7, '2026-04-22 08:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739284, '找一起健身的小伙伴', '办了健身房年卡，但是一个人去总是坚持不下来。想找几个一起健身的小伙伴，互相鼓励，一起变强！', 8, 1008, 'ezzy2', NULL, NULL, NULL, NULL, 0, 1, 234, 5, '2026-04-21 19:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739285, '有没有人知道学校附近的快递点几点关门？', '每次下课去取快递都关门了，有知道具体营业时间的吗？或者有没有代取快递的服务？', 9, 1003, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 190, 4, '2026-04-23 19:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739286, '分享一个校园WiFi提速小技巧', '发现一个校园网提速的方法：连接edu网后，把DNS改成114.114.114.114，网速会快很多！亲测有效，打游戏延迟从200ms降到了50ms。', 9, 1005, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 678, 12, '2026-04-22 22:00:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739287, '学校打印店推荐', '给大家推荐一个打印店，在学校南门出去左转200米，叫\"文印中心\"。黑白打印5分钱一张，彩打2毛，比校内便宜一半。老板人也很好，可以讲价。', 9, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 0, 1, 456, 8, '2026-04-21 13:30:00', '2026-05-03 11:30:01');
INSERT INTO `post` VALUES (2050470226393739288, '捡到一个AirPods Pro充电仓', '今天下午在图书馆三楼捡到一个AirPods Pro充电仓，白色的，没有耳机在里面。放在图书馆一楼失物招领处了，失主看到可以去认领。', 1, 1001, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 234, 5, '2026-04-23 14:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739289, '食堂捡到学生卡', '中午在二食堂捡到一张学生卡，名字叫\"刘小明\"，计算机学院的。已经交给食堂阿姨了，去一楼窗口找阿姨领取。', 1, 1003, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 189, 3, '2026-04-22 12:15:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739290, '操场捡到一把雨伞', '昨晚下雨在操场看台下面捡到一把黑色折叠伞，品牌是天堂的。有认识的帮忙转告一下，放在体育馆门口的伞架上了。', 1, 1005, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 67, 1, '2026-04-21 08:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739291, '图书馆偶遇心动女生', '今天下午在图书馆五楼自习，对面坐了一个穿白色卫衣扎马尾的女生，一直在看高数，认真的样子好好看。鼓起勇气想搭讪但是她收拾东西走了，有没有人认识她呀？', 3, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 567, 12, '2026-04-23 18:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739292, '想认识经常在操场跑步的那个男生', '每天晚上八点左右在操场跑步的那个男生，穿着蓝色Nike运动鞋，跑得很快。想认识一下，有女朋友吗？', 3, 1006, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 456, 8, '2026-04-22 21:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739293, '感谢昨天帮我修电脑的学长', '昨天电脑突然蓝屏了，在群里求助，一个学长主动来帮我重装了系统，忙了两个多小时。学长人真的很好，虽然不知道你的名字，但是真的很感谢你！', 3, 1004, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 345, 6, '2026-04-21 20:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739294, '招校园外卖骑手 时间自由', '校内外卖平台招骑手，按单结算，每单3-5元，高峰期单量多。时间自由安排，不影响上课。有电动车优先，没车的可以租。联系方式：微信campus_delivery', 4, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 890, 15, '2026-04-23 09:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739295, '周末家教招聘 数学物理', '培训机构招周末家教老师，教高中数学或物理，时薪80-120元。要求本科在读，有耐心。地点在市区，可以报销公交费。', 4, 1001, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 678, 9, '2026-04-22 10:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739296, '食堂招兼职打饭阿姨', '二食堂窗口招兼职，中午11点到1点，晚上5点到7点，每小时15元，包饭。能长期做的优先。', 4, 1003, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 456, 7, '2026-04-21 11:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739297, '摄影协会招新啦！', '新学期摄影协会开始招新了！我们有专业的摄影设备可以借用，每周有摄影课程和外拍活动。不管你是小白还是大佬，只要你热爱摄影，都欢迎加入！本周六下午2点在学生活动中心有招新宣讲会。', 5, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 345, 5, '2026-04-23 12:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739298, '篮球社招新 男女不限', '篮球社开始招新了！我们每周三和周六下午有训练，还会组织校内联赛。男女不限，只要热爱篮球就行。这周五下午在体育馆集合，记得穿运动装备。', 5, 1004, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 234, 4, '2026-04-22 15:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739299, '编程爱好者协会招新', '计协招新！我们有ACM竞赛队、Web开发组、AI研究组。定期举办Hackathon和技术分享会。不管你是什么专业，只要对编程感兴趣都可以加入。', 5, 1008, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 567, 8, '2026-04-21 14:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739300, '五一拼车回呼和浩特', '五一放假想拼车回呼和浩特，4月30号下午出发，可以坐3个人。油费AA，大概每人50块。有行李的提前说一声，后备箱空间够。', 6, 1005, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 234, 6, '2026-04-23 16:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739301, '端午拼车去包头', '端午节想回包头，6月7号早上出发，找2-3个人拼车。走高速大概3小时，费用AA。司机是我，驾龄5年，安全放心。', 6, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 189, 3, '2026-04-22 17:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739302, '转租：学校附近一居室', '因为实习要搬走，转租学校东门附近的一居室，月租800，水电自理。房间很干净，有独立卫生间，可以做饭。租期到8月底，可以续租。', 7, 1006, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 345, 4, '2026-04-23 11:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739303, '求租：学校附近两居室', '和室友想在学校附近租个两居室，预算1500以内，要有空调和洗衣机。最好离学校近，步行10分钟以内。有房源的请联系我。', 7, 1001, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 234, 2, '2026-04-22 09:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739304, '找考研搭子 互相监督', '准备考2027年研究生，目标是985计算机专业。找一个一起学习的搭子，可以互相监督打卡、分享资料、讨论问题。每天去图书馆自习，希望能坚持到考研结束。', 8, 1002, 'hbeu', NULL, NULL, NULL, NULL, 1, 1, 456, 10, '2026-04-23 07:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739305, '四级备考小组招人', '组了一个四级备考小组，目前有5个人，每天在群里打卡背单词、做真题。目标是6月份一次过！想加入的私信我。', 8, 1004, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 345, 7, '2026-04-22 08:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739306, '找一起健身的小伙伴', '办了健身房年卡，但是一个人去总是坚持不下来。想找几个一起健身的小伙伴，互相鼓励，一起变强！', 8, 1008, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 234, 5, '2026-04-21 19:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739307, '有没有人知道学校附近的快递点几点关门？', '每次下课去取快递都关门了，有知道具体营业时间的吗？或者有没有代取快递的服务？', 9, 1003, 'ezzy', NULL, NULL, NULL, NULL, 1, 1, 191, 4, '2026-04-23 19:30:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739308, '分享一个校园WiFi提速小技巧', '发现一个校园网提速的方法：连接edu网后，把DNS改成114.114.114.114，网速会快很多！亲测有效，打游戏延迟从200ms降到了50ms。', 9, 1005, 'ezsy', NULL, NULL, NULL, NULL, 1, 1, 678, 12, '2026-04-22 22:00:00', '2026-05-03 11:54:47');
INSERT INTO `post` VALUES (2050470226393739309, '学校打印店推荐', '给大家推荐一个打印店，在学校南门出去左转200米，叫\"文印中心\"。黑白打印5分钱一张，彩打2毛，比校内便宜一半。老板人也很好，可以讲价。', 9, 1007, 'ezzy2', NULL, NULL, NULL, NULL, 1, 1, 456, 8, '2026-04-21 13:30:00', '2026-05-03 11:54:47');

-- ----------------------------
-- Table structure for post_comment
-- ----------------------------
DROP TABLE IF EXISTS `post_comment`;
CREATE TABLE `post_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `post_id` bigint NOT NULL COMMENT '帖子ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父评论ID，用于楼中楼，0表示一级评论',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_post_id`(`post_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050480823478988847 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '帖子评论表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of post_comment
-- ----------------------------
INSERT INTO `post_comment` VALUES (2050480794966110210, 2050470226393739265, 2050458588781395969, 0, 'ad', 1, '2026-05-02 15:41:32');
INSERT INTO `post_comment` VALUES (2050480823478988802, 2050470226393739265, 2050458588781395969, 0, '我我我我', 1, '2026-05-02 15:41:39');
INSERT INTO `post_comment` VALUES (2050480823478988803, 1, 1002, 0, '我的！我的！今天下午确实去了图书馆三楼，马上去认领！', 1, '2026-04-23 15:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988804, 1, 1003, 0, '好人一生平安', 1, '2026-04-23 15:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988805, 1, 1004, 1, '恭喜找到失主！', 1, '2026-04-23 15:45:00');
INSERT INTO `post_comment` VALUES (2050480823478988806, 4, 1004, 0, '五楼白色卫衣扎马尾的？我也见过！确实很好看', 1, '2026-04-23 19:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988807, 4, 1006, 0, '哈哈勇敢冲！下次直接上去要微信', 1, '2026-04-23 19:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988808, 4, 1001, 0, '加油兄弟，期待你的好消息', 1, '2026-04-23 20:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988809, 4, 1008, 4, '我好像认识，是经管学院的', 1, '2026-04-23 20:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988810, 4, 1002, 4, '经管学院大二的，叫什么不确定', 1, '2026-04-23 21:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988811, 7, 1001, 0, '有电动车的可以吗？', 1, '2026-04-23 10:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988812, 7, 1005, 0, '周末可以兼职吗？', 1, '2026-04-23 10:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988813, 7, 1007, 9, '可以的，有电动车优先', 1, '2026-04-23 11:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988814, 7, 1007, 10, '周末也可以，时间自由安排', 1, '2026-04-23 11:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988815, 7, 1003, 0, '一单3-5块，一天能跑多少单？', 1, '2026-04-23 12:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988816, 7, 1007, 13, '高峰期一天能跑30-50单', 1, '2026-04-23 12:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988817, 17, 1004, 0, '我也准备考计算机！一起呀', 1, '2026-04-23 08:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988818, 17, 1006, 0, '目标院校定了吗？', 1, '2026-04-23 08:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988819, 17, 1002, 15, '私信聊！', 1, '2026-04-23 09:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988820, 17, 1002, 16, '想考浙大，但还没最终确定', 1, '2026-04-23 09:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988821, 21, 1001, 0, '真的假的？我试试', 1, '2026-04-22 22:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988822, 21, 1003, 0, '卧槽真的有用！感谢大佬', 1, '2026-04-22 23:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988823, 21, 1005, 19, '亲测有效，打王者延迟降了好多', 1, '2026-04-22 23:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988824, 21, 1007, 0, '已收藏，感谢分享', 1, '2026-04-23 00:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988825, 1, 1002, 0, '我的！我的！今天下午确实去了图书馆三楼，马上去认领！', 1, '2026-04-23 15:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988826, 1, 1003, 0, '好人一生平安', 1, '2026-04-23 15:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988827, 1, 1004, 1, '恭喜找到失主！', 1, '2026-04-23 15:45:00');
INSERT INTO `post_comment` VALUES (2050480823478988828, 4, 1004, 0, '五楼白色卫衣扎马尾的？我也见过！确实很好看', 1, '2026-04-23 19:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988829, 4, 1006, 0, '哈哈勇敢冲！下次直接上去要微信', 1, '2026-04-23 19:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988830, 4, 1001, 0, '加油兄弟，期待你的好消息', 1, '2026-04-23 20:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988831, 4, 1008, 4, '我好像认识，是经管学院的', 1, '2026-04-23 20:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988832, 4, 1002, 4, '经管学院大二的，叫什么不确定', 1, '2026-04-23 21:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988833, 7, 1001, 0, '有电动车的可以吗？', 1, '2026-04-23 10:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988834, 7, 1005, 0, '周末可以兼职吗？', 1, '2026-04-23 10:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988835, 7, 1007, 9, '可以的，有电动车优先', 1, '2026-04-23 11:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988836, 7, 1007, 10, '周末也可以，时间自由安排', 1, '2026-04-23 11:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988837, 7, 1003, 0, '一单3-5块，一天能跑多少单？', 1, '2026-04-23 12:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988838, 7, 1007, 13, '高峰期一天能跑30-50单', 1, '2026-04-23 12:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988839, 17, 1004, 0, '我也准备考计算机！一起呀', 1, '2026-04-23 08:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988840, 17, 1006, 0, '目标院校定了吗？', 1, '2026-04-23 08:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988841, 17, 1002, 15, '私信聊！', 1, '2026-04-23 09:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988842, 17, 1002, 16, '想考浙大，但还没最终确定', 1, '2026-04-23 09:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988843, 21, 1001, 0, '真的假的？我试试', 1, '2026-04-22 22:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988844, 21, 1003, 0, '卧槽真的有用！感谢大佬', 1, '2026-04-22 23:00:00');
INSERT INTO `post_comment` VALUES (2050480823478988845, 21, 1005, 19, '亲测有效，打王者延迟降了好多', 1, '2026-04-22 23:30:00');
INSERT INTO `post_comment` VALUES (2050480823478988846, 21, 1007, 0, '已收藏，感谢分享', 1, '2026-04-23 00:00:00');

-- ----------------------------
-- Table structure for report
-- ----------------------------
DROP TABLE IF EXISTS `report`;
CREATE TABLE `report`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `type` int NOT NULL COMMENT '举报类型：1商品，2帖子，3评论',
  `target_id` bigint NOT NULL COMMENT '被举报对象ID',
  `user_id` bigint NOT NULL COMMENT '举报用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '举报内容',
  `status` int NULL DEFAULT 0 COMMENT '状态：0未处理，1已处理',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `handle_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_type`(`type` ASC) USING BTREE,
  INDEX `idx_target_id`(`target_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '举报表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of report
-- ----------------------------

-- ----------------------------
-- Table structure for school
-- ----------------------------
DROP TABLE IF EXISTS `school`;
CREATE TABLE `school`  (
  `id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学校ID（字符串）',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学校名称',
  `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学校logo',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学校表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of school
-- ----------------------------
INSERT INTO `school` VALUES ('ezsy', '鄂生态', 'https://pic.baike.soso.com/ugc/baikepic2/11195/20160802190023-799864705.jpg/300', 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `school` VALUES ('ezzy', '鄂应院东胜', 'https://img.gaoxiaojob.com/uploads/company_logo/20230625095058_61263.png', 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `school` VALUES ('ezzy2', '鄂职院', 'https://pic.baike.soso.com/ugc/baikepic2/15408/20150601142241-569152343.jpg/300', 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `school` VALUES ('hbeu', '鄂应院康巴什', 'https://img.gaoxiaojob.com/uploads/company_logo/20230625095058_61263.png', 1, '2026-03-28 22:06:29', '2026-03-28 22:06:29');
INSERT INTO `school` VALUES ('test_school', '????', 'https://example.com/logo.jpg', 0, '2026-05-01 15:14:17', '2026-05-01 15:14:51');

-- ----------------------------
-- Table structure for signin_record
-- ----------------------------
DROP TABLE IF EXISTS `signin_record`;
CREATE TABLE `signin_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `signin_date` date NOT NULL COMMENT '签到日期',
  `reward_points` int NOT NULL COMMENT '奖励积分',
  `continuous_days` int NULL DEFAULT 1 COMMENT '签到时的连续天数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_date`(`user_id` ASC, `signin_date` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2052631272714788866 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '签到记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of signin_record
-- ----------------------------
INSERT INTO `signin_record` VALUES (2038479603362238466, 2038256744585089025, '2026-03-30', 10, 1, '2026-03-30 12:53:05');
INSERT INTO `signin_record` VALUES (2050413938641563649, 1, '2026-05-02', 10, 1, '2026-05-02 11:15:52');
INSERT INTO `signin_record` VALUES (2050458628866359298, 2050458588781395969, '2026-05-02', 10, 1, '2026-05-02 14:13:27');
INSERT INTO `signin_record` VALUES (2050750334116569090, 2050458588781395969, '2026-05-03', 10, 2, '2026-05-03 09:32:35');
INSERT INTO `signin_record` VALUES (2050819419974139907, 2050819104533118978, '2026-05-03', 10, 1, '2026-05-03 14:07:06');
INSERT INTO `signin_record` VALUES (2052631272714788865, 2050819104533118978, '2026-05-08', 10, 1, '2026-05-08 06:06:46');

-- ----------------------------
-- Table structure for study_resource
-- ----------------------------
DROP TABLE IF EXISTS `study_resource`;
CREATE TABLE `study_resource`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '资源ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资源标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '资源描述',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资源分类：notes-课堂笔记, exam-考试资料, textbook-教材教辅, course-网课资源, software-软件工具, other-其他资源',
  `school_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属学校ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '发布者ID',
  `price` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '价格，0表示免费',
  `images` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片URL，多个用逗号分隔',
  `file_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '资源文件URL',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览次数',
  `download_count` int NULL DEFAULT 0 COMMENT '下载次数',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：0-下架，1-正常',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_school_id`(`school_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学习资源表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of study_resource
-- ----------------------------
INSERT INTO `study_resource` VALUES (1, '高等数学复习笔记', '涵盖高数上下册所有知识点，重点公式整理', 'notes', '1', 1, 0.00, 'http://localhost:9000/campus-second-hand-trading/images/study-resource/2026/05/05/a3f634f3-25db-4515-91d6-3e9b1ec050c7.png', 'https://blog.csdn.net/yaosichengalpha/article/details/145342703', 0, 0, 1, '2026-05-03 11:17:33', '2026-05-05 22:47:45');
INSERT INTO `study_resource` VALUES (2, '大学英语四级真题合集', '近10年四级真题及详细解析', 'exam', '1', 1, 0.00, '', '', 0, 0, 1, '2026-05-03 11:17:33', '2026-05-05 22:45:14');
INSERT INTO `study_resource` VALUES (3, 'Python编程入门教程', '从零开始学Python，含代码示例', 'course', '1', 1, 0.00, NULL, NULL, 0, 0, 1, '2026-05-03 11:17:33', '2026-05-03 11:17:33');
INSERT INTO `study_resource` VALUES (4, '考研政治背诵资料', '2024考研政治核心考点整理', 'textbook', '1', 1, 0.00, '', '', 0, 0, 1, '2026-05-03 11:17:33', '2026-05-05 22:45:20');
INSERT INTO `study_resource` VALUES (5, 'MATLAB软件安装包及教程', 'MATLAB R2023b安装包+入门教程', 'software', '1', 1, 0.00, NULL, NULL, 0, 0, 1, '2026-05-03 11:17:33', '2026-05-03 11:17:33');
INSERT INTO `study_resource` VALUES (6, '大学物理实验报告模板', '物理实验报告写作模板及注意事项', 'other', '1', 1, 0.00, NULL, NULL, 0, 0, 1, '2026-05-03 11:17:33', '2026-05-03 11:17:33');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `role` int NULL DEFAULT 0 COMMENT '角色：0普通用户，1管理员',
  `school_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学校ID',
  `openid` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '微信openid',
  `status` int NULL DEFAULT 1 COMMENT '状态：1正常，0删除',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `student_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学号',
  `student_card_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学生证图片地址',
  `is_auth` tinyint(1) NOT NULL DEFAULT 0 COMMENT '认证状态：0未认证 1已认证 2驳回',
  `auth_time` datetime NULL DEFAULT NULL COMMENT '认证通过时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE,
  UNIQUE INDEX `uk_openid`(`openid` ASC) USING BTREE,
  INDEX `idx_school_id`(`school_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050819104533118979 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'YANG', '5a05211ec33a102cb3665ac8b42fd3d0', '管理员', 'https://placehold.co/100x100', '13800138000', 1, 'hbeu', NULL, 1, '2026-03-28 22:06:29', '2026-03-30 12:58:44', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1001, 'testuser1', 'e10adc3949ba59abbe56e057f20f883e', '张三', 'https://api.dicebear.com/7.x/avataaars/svg?seed=zhangsan', '13800000001', 0, 'hbeu', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1002, 'testuser2', 'e10adc3949ba59abbe56e057f20f883e', '李四', 'https://api.dicebear.com/7.x/avataaars/svg?seed=lisi', '13800000002', 0, 'hbeu', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1003, 'testuser3', 'e10adc3949ba59abbe56e057f20f883e', '王五', 'https://api.dicebear.com/7.x/avataaars/svg?seed=wangwu', '13800000003', 0, 'ezzy', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1004, 'testuser4', 'e10adc3949ba59abbe56e057f20f883e', '赵六', 'https://api.dicebear.com/7.x/avataaars/svg?seed=zhaoliu', '13800000004', 0, 'ezzy', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1005, 'testuser5', 'e10adc3949ba59abbe56e057f20f883e', '孙七', 'https://api.dicebear.com/7.x/avataaars/svg?seed=sunqi', '13800000005', 0, 'ezsy', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1006, 'testuser6', 'e10adc3949ba59abbe56e057f20f883e', '周八', 'https://api.dicebear.com/7.x/avataaars/svg?seed=zhouba', '13800000006', 0, 'ezsy', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1007, 'testuser7', 'e10adc3949ba59abbe56e057f20f883e', '吴九', 'https://api.dicebear.com/7.x/avataaars/svg?seed=wujiu', '13800000007', 0, 'ezzy2', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (1008, 'testuser8', 'e10adc3949ba59abbe56e057f20f883e', '郑十', 'https://api.dicebear.com/7.x/avataaars/svg?seed=zhengshi', '13800000008', 0, 'ezzy2', NULL, 1, '2026-05-03 11:30:01', '2026-05-03 11:30:01', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (2038256744585089025, 'wx_1774793251542', '', 'Nothing serious', 'http://tmp/wl27-qtyeR-Ra486b5c60871392ed4bdc070e2e7e212.jpeg', NULL, 0, 'hbeu', 'dev_openid_1774793251536', 1, '2026-03-29 22:07:31', '2026-03-29 22:07:31', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (2050434296681267201, 'wx_1777696606222', '', 'Nothing serious', 'http://tmp/pCrMs73mUh7S1abd82675304aa8d0b70316cddfc8905.jpeg', NULL, 0, 'hbeu', 'dev_openid_1777696606218', 1, '2026-05-02 12:36:46', '2026-05-02 12:36:46', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (2050458588781395969, 'wx_1777702397897', '', 'Nothing serious', 'http://tmp/Txm3H_QLd3U2a098124d21763433600c787c1497921a.jpeg', NULL, 0, 'hbeu', 'dev_openid_1777702397893', 1, '2026-05-02 14:13:17', '2026-05-02 14:13:17', NULL, NULL, 0, NULL);
INSERT INTO `user` VALUES (2050819104533118978, 'wx_1777788351552', '', 'Nothing serious', 'wxfile://tmp_4577400b9797ca19df5c3a30f127398fc2955240451bbd82.jpg', NULL, 0, 'hbeu', 'dev_openid_1777788351551', 1, '2026-05-03 14:05:51', '2026-05-03 14:05:51', NULL, NULL, 0, NULL);

-- ----------------------------
-- Table structure for user_points
-- ----------------------------
DROP TABLE IF EXISTS `user_points`;
CREATE TABLE `user_points`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `total_points` int NULL DEFAULT 0 COMMENT '总积分',
  `continuous_days` int NULL DEFAULT 0 COMMENT '连续签到天数',
  `total_days` int NULL DEFAULT 0 COMMENT '累计签到天数',
  `last_signin_date` date NULL DEFAULT NULL COMMENT '最后签到日期',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2050819419974139907 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户积分表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_points
-- ----------------------------
INSERT INTO `user_points` VALUES (2038479603337072642, 2038256744585089025, 10, 1, 1, '2026-03-30', '2026-03-30 12:53:05', '2026-03-30 12:53:05');
INSERT INTO `user_points` VALUES (2050413938377322497, 1, 10, 1, 1, '2026-05-02', '2026-05-02 11:15:52', '2026-05-02 11:15:52');
INSERT INTO `user_points` VALUES (2050458628799250434, 2050458588781395969, 20, 2, 2, '2026-05-03', '2026-05-02 14:13:27', '2026-05-02 14:13:27');
INSERT INTO `user_points` VALUES (2050819419974139906, 2050819104533118978, 20, 1, 2, '2026-05-08', '2026-05-03 14:07:06', '2026-05-03 14:07:06');

SET FOREIGN_KEY_CHECKS = 1;
