# 校园二手交易平台 - 开发文档

## 一、项目概述

### 1.1 项目简介
校园二手交易平台是一个基于微信小程序的校园二手物品交易系统，旨在为高校学生提供便捷的二手物品买卖服务。平台支持商品发布、浏览、搜索、收藏、评论、聊天、积分签到、学习资源共享、校园社交广场等功能。

### 1.2 主要功能模块
1. **用户系统**：微信登录、用户信息管理、学生认证
2. **商品交易**：商品发布、浏览、搜索、详情、收藏、评论
3. **即时通讯**：用户间聊天、消息通知
4. **订单管理**：订单创建、状态管理
5. **积分系统**：签到积分、积分商城、积分排行
6. **学习资源共享**：学习资料上传、下载、分类
7. **校园广场**：校园社交、帖子发布、评论互动
8. **管理后台**：数据统计、用户管理、商品管理、订单管理、内容审核

### 1.3 项目架构
```
campus-second-hand-trading-master/
├── src/                          # Spring Boot 后端
├── 13/                           # 微信小程序前端
├── admin/                        # 管理后台前端 (Vue 3)
├── minio/                        # MinIO 对象存储
├── upload/                       # 本地文件上传目录
├── pom.xml                       # Maven 配置文件
└── 开发文档.md                   # 本文档
```

---

## 二、技术栈

### 2.1 后端技术栈
| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.5.0 | 应用框架 |
| Java | 17 | 编程语言 |
| MyBatis Plus | 3.5.11 | ORM 框架 |
| MySQL | 8.0+ | 关系型数据库 |
| Redis | - | 缓存数据库 |
| MinIO | 8.5.7 | 对象存储服务 |
| Spring Security | - | 安全框架 |
| JWT (jjwt) | 0.11.5 | JSON Web Token |
| Lombok | 1.18.44 | Java 代码简化工具 |
| Knife4j | 4.4.0 | API 文档 |

### 2.2 小程序前端技术栈
| 技术 | 说明 |
|------|------|
| 微信小程序原生框架 | 基础框架 |
| WXML / WXSS / JS | 页面结构 / 样式 / 逻辑 |
| 微信云开发 | 云函数 (AI Agent、内容审核) |

### 2.3 管理后台前端技术栈
| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 3.3.0 | 前端框架 |
| Vite | 4.5.0 | 构建工具 |
| Element Plus | 2.4.0 | UI 组件库 |
| Vue Router | 4.2.0 | 路由管理 |
| Pinia | 2.1.0 | 状态管理 |
| Axios | 1.6.0 | HTTP 客户端 |

---

## 三、环境搭建

### 3.1 开发环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+
- MinIO (可选，本地文件存储)
- Node.js 16+ (管理后台)
- 微信开发者工具 (小程序)

### 3.2 后端环境搭建

#### 3.2.1 数据库配置
1. 创建数据库：
```sql
CREATE DATABASE campus_trade DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行初始化脚本：
```bash
mysql -u root -p campus_trade < src/main/resources/db/init.sql
```

3. 导入测试数据（可选）：
```bash
mysql -u root -p campus_trade < src/main/resources/db/mock_data.sql
```

#### 3.2.2 配置文件
编辑 `src/main/resources/application-dev.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_trade?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: '123456'
    driver-class-name: com.mysql.cj.jdbc.Driver
  redis:
    host: localhost
    port: 6379
    password: 
    database: 0

server:
  port: 8080

upload:
  base-path: D:/campus-second-hand-trading-master/upload/

minio:
  endpoint: http://localhost:9000
  access-key: admin
  secret-key: 12345678
  bucket-name: campus-second-hand-trading
```

#### 3.2.3 启动后端服务
```bash
# 在项目根目录执行
mvn spring-boot:run
```

### 3.3 小程序环境搭建
1. 打开微信开发者工具
2. 导入项目：选择 `13/` 目录
3. 填写 AppID：`wx7dc1cc462865c6de`
4. 配置请求地址：编辑 `13/utils/request.js`

```javascript
// 开发环境使用 localhost
const BASE_URL = 'http://localhost:8080/api'
const SERVER_BASE_URL = 'http://localhost:8080'

// 真机调试时使用局域网 IP
// const BASE_URL = 'http://192.168.x.x:8080/api'
// const SERVER_BASE_URL = 'http://192.168.x.x:8080'
```

### 3.4 管理后台环境搭建
```bash
# 进入 admin 目录
cd admin

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

访问地址：`http://localhost:5173`
默认账号：`admin / 123456`

---

## 四、数据库设计

### 4.1 数据库表结构总览
数据库名称：`campus_trade`

| 表名 | 说明 | 主要字段 |
|------|------|----------|
| user | 用户表 | id, username, password, nickname, avatar, phone, role, school_id, openid, status |
| goods | 商品表 | id, name, price, description, category_id, user_id, school_id, images, status |
| category | 商品分类表 | id, name, icon, sort, status |
| orders | 订单表 | id, order_no, goods_id, buyer_id, seller_id, price, status |
| post | 帖子表 | id, title, content, type, user_id, school_id, images, audit_status |
| post_comment | 帖子评论表 | id, post_id, user_id, parent_id, content |
| comment | 商品评论表 | id, goods_id, user_id, content |
| collect | 收藏表 | id, user_id, goods_id, post_id |
| message | 聊天消息表 | id, conversation_id, sender_id, receiver_id, content, type |
| conversation | 会话表 | id, user1_id, user2_id, goods_id, last_message |
| banner | 轮播图表 | id, title, image, url, sort |
| school | 学校表 | id, name, logo, status |
| report | 举报表 | id, type, target_id, user_id, content, status |
| study_resource | 学习资源表 | id, title, description, category, user_id, price, file_url |
| user_points | 用户积分表 | id, user_id, total_points, continuous_days, total_days |
| signin_record | 签到记录表 | id, user_id, signin_date, reward_points |
| points_log | 积分流水表 | id, user_id, points, type, description |
| student_card_auth | 学生证认证表 | id, user_id, openid, student_id, image_path, status |

### 4.2 核心表结构

#### 4.2.1 用户表 (user)
```sql
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) DEFAULT NULL COMMENT '用户名',
  `password` varchar(100) DEFAULT NULL COMMENT '密码',
  `nickname` varchar(50) NOT NULL COMMENT '昵称',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `role` int DEFAULT '0' COMMENT '角色：0普通用户，1管理员',
  `school_id` varchar(20) DEFAULT NULL COMMENT '学校ID',
  `openid` varchar(100) DEFAULT NULL COMMENT '微信openid',
  `status` int DEFAULT '1' COMMENT '状态：1正常，0删除',
  `is_auth` tinyint(1) NOT NULL DEFAULT '0' COMMENT '认证状态：0未认证 1已认证 2驳回',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_openid` (`openid`),
  KEY `idx_school_id` (`school_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
```

#### 4.2.2 商品表 (goods)
```sql
CREATE TABLE `goods` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL COMMENT '商品名称',
  `price` double NOT NULL COMMENT '商品价格',
  `product_description` text COMMENT '商品描述',
  `trade_method` varchar(100) DEFAULT NULL COMMENT '交易方式',
  `contact_info` varchar(100) DEFAULT NULL COMMENT '联系方式',
  `item_condition` varchar(50) DEFAULT NULL COMMENT '成色',
  `category_id` varchar(20) DEFAULT NULL COMMENT '分类ID',
  `user_id` bigint NOT NULL COMMENT '发布用户ID',
  `school_id` varchar(20) DEFAULT NULL COMMENT '学校ID',
  `images` text COMMENT '商品图片，多个用逗号分隔',
  `status` int DEFAULT '1' COMMENT '状态：1正常，0删除',
  `view_count` int DEFAULT '0' COMMENT '浏览次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_school_id` (`school_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';
```

#### 4.2.3 订单表 (orders)
```sql
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_no` varchar(64) NOT NULL COMMENT '订单号',
  `goods_id` bigint DEFAULT NULL COMMENT '商品ID',
  `goods_name` varchar(255) DEFAULT NULL COMMENT '商品名称',
  `goods_image` varchar(500) DEFAULT NULL COMMENT '商品图片',
  `buyer_id` bigint DEFAULT NULL COMMENT '买家ID',
  `buyer_name` varchar(100) DEFAULT NULL COMMENT '买家名称',
  `seller_id` bigint DEFAULT NULL COMMENT '卖家ID',
  `seller_name` varchar(100) DEFAULT NULL COMMENT '卖家名称',
  `price` double DEFAULT '0' COMMENT '成交价格',
  `status` int DEFAULT '0' COMMENT '状态：0待付款，1待发货，2已完成，3已取消',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `contact_info` varchar(255) DEFAULT NULL COMMENT '联系方式',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';
```

#### 4.2.4 帖子表 (post)
```sql
CREATE TABLE `post` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) NOT NULL COMMENT '帖子标题',
  `content` text NOT NULL COMMENT '帖子内容',
  `type` int NOT NULL COMMENT '帖子类型：1失物招领，2表白墙，3兼职信息，4社团招新，5拼车回家，6附近租房，7学习搭子，8其他',
  `user_id` bigint NOT NULL COMMENT '发布用户ID',
  `school_id` varchar(20) DEFAULT NULL COMMENT '学校ID',
  `images` text COMMENT '帖子图片，多个用逗号分隔',
  `location` varchar(255) DEFAULT NULL COMMENT '位置信息',
  `audit_status` int DEFAULT '1' COMMENT '审核状态：0待审核，1已通过，2已拒绝',
  `status` int DEFAULT '1' COMMENT '状态：1正常，0删除',
  `view_count` int DEFAULT '0' COMMENT '浏览次数',
  `comment_count` int DEFAULT '0' COMMENT '评论次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_type` (`type`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_school_id` (`school_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='帖子表';
```

#### 4.2.5 学习资源表 (study_resource)
```sql
CREATE TABLE `study_resource` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) NOT NULL COMMENT '资源标题',
  `description` text COMMENT '资源描述',
  `category` varchar(50) NOT NULL COMMENT '资源分类：notes, exam, textbook, course, software, other',
  `school_id` varchar(50) DEFAULT NULL COMMENT '所属学校ID',
  `user_id` bigint DEFAULT NULL COMMENT '发布者ID',
  `price` decimal(10,2) DEFAULT '0' COMMENT '价格，0表示免费',
  `images` varchar(500) DEFAULT NULL COMMENT '图片URL',
  `file_url` varchar(500) DEFAULT NULL COMMENT '资源文件URL',
  `view_count` int DEFAULT '0' COMMENT '浏览次数',
  `download_count` int DEFAULT '0' COMMENT '下载次数',
  `status` tinyint DEFAULT '1' COMMENT '状态：0-下架，1-正常',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_school_id` (`school_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学习资源表';
```

#### 4.2.6 积分表 (user_points)
```sql
CREATE TABLE `user_points` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `total_points` int DEFAULT '0' COMMENT '总积分',
  `continuous_days` int DEFAULT '0' COMMENT '连续签到天数',
  `total_days` int DEFAULT '0' COMMENT '累计签到天数',
  `last_signin_date` date DEFAULT NULL COMMENT '最后签到日期',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户积分表';
```

---

## 五、后端架构设计

### 5.1 项目结构
```
src/main/java/com/school/
├── CampusTradeApplication.java    # 启动类
├── config/                        # 配置类
│   ├── WebConfig.java            # Web 配置 (拦截器、静态资源)
│   ├── SecurityConfig.java       # Spring Security 配置
│   ├── CorsConfig.java           # 跨域配置
│   ├── MyBatisPlusConfig.java    # MyBatis Plus 配置
│   ├── JacksonConfig.java        # Jackson 序列化配置
│   ├── RedisConfig.java          # Redis 配置
│   ├── MinioConfig.java          # MinIO 配置
│   └── SwaggerConfig.java        # API 文档配置
├── common/                        # 公共类
│   ├── Result.java               # 统一响应结果
│   ├── ResultCodeEnum.java       # 结果码枚举
│   ├── BusinessException.java    # 业务异常
│   ├── GlobalExceptionHandler.java # 全局异常处理
│   ├── MyMetaObjectHandler.java  # MyBatis Plus 自动填充
│   ├── JwtInterceptor.java       # JWT 拦截器
│   └── AdminInterceptor.java     # 管理员拦截器
├── util/                          # 工具类
│   ├── JwtUtil.java              # JWT 工具
│   ├── RedisUtil.java            # Redis 工具
│   ├── PasswordUtil.java         # 密码工具
│   ├── FileUploadUtil.java       # 文件上传工具
│   └── SensitiveWordUtil.java    # 敏感词工具
├── user/                          # 用户模块
│   ├── controller/
│   │   ├── UserController.java
│   │   └── StudentCardAuthController.java
│   ├── service/
│   │   ├── UserService.java
│   │   └── impl/UserServiceImpl.java
│   ├── mapper/
│   │   └── UserMapper.java
│   ├── entity/
│   │   ├── User.java
│   │   └── StudentCardAuth.java
│   └── vo/
│       ├── UserInfoVO.java
│       ├── LoginRequestVO.java
│       ├── WxLoginVO.java
│       └── RegisterVO.java
├── goods/                         # 商品模块
│   ├── controller/
│   │   ├── GoodsController.java
│   │   └── CategoryController.java
│   ├── service/
│   │   ├── GoodsService.java
│   │   └── impl/GoodsServiceImpl.java
│   ├── mapper/
│   │   └── GoodsMapper.java
│   ├── entity/
│   │   ├── Goods.java
│   │   └── Category.java
│   └── vo/
│       ├── GoodsDetailVO.java
│       ├── GoodsVO.java
│       └── GoodsListVO.java
├── order/                         # 订单模块
│   ├── controller/
│   │   └── AdminOrderController.java
│   ├── service/
│   │   └── OrderService.java
│   ├── mapper/
│   │   └── OrderMapper.java
│   └── entity/
│       └── Order.java
├── post/                          # 帖子模块
│   ├── controller/
│   │   └── PostController.java
│   ├── service/
│   │   └── PostService.java
│   ├── mapper/
│   │   └── PostMapper.java
│   ├── entity/
│   │   └── Post.java
│   └── vo/
│       ├── PostVO.java
│       └── PostListVO.java
├── comment/                       # 评论模块
│   ├── controller/
│   │   └── CommentController.java
│   ├── service/
│   │   └── CommentService.java
│   ├── mapper/
│   │   └── CommentMapper.java
│   └── entity/
│       ├── Comment.java
│       └── PostComment.java
├── collect/                       # 收藏模块
│   ├── controller/
│   │   └── CollectController.java
│   ├── service/
│   │   └── CollectService.java
│   ├── mapper/
│   │   └── CollectMapper.java
│   └── entity/
│       └── Collect.java
├── chat/                          # 聊天模块
│   ├── controller/
│   │   └── ChatController.java
│   ├── service/
│   │   └── ChatService.java
│   ├── mapper/
│   │   └── ChatMapper.java
│   └── entity/
│       ├── Message.java
│       └── Conversation.java
├── banner/                        # 轮播图模块
│   ├── controller/
│   │   └── BannerController.java
│   ├── service/
│   │   └── BannerService.java
│   ├── mapper/
│   │   └── BannerMapper.java
│   └── entity/
│       └── Banner.java
├── school/                        # 学校模块
│   ├── controller/
│   │   └── SchoolController.java
│   ├── service/
│   │   └── SchoolService.java
│   ├── mapper/
│   │   └── SchoolMapper.java
│   └── entity/
│       └── School.java
├── report/                        # 举报模块
│   ├── controller/
│   │   └── ReportController.java
│   ├── service/
│   │   └── ReportService.java
│   ├── mapper/
│   │   └── ReportMapper.java
│   └── entity/
│       └── Report.java
├── points/                        # 积分模块
│   ├── controller/
│   │   └── PointsController.java
│   ├── service/
│   │   └── PointsService.java
│   ├── mapper/
│   │   └── PointsMapper.java
│   ├── entity/
│   │   ├── UserPoints.java
│   │   ├── SigninRecord.java
│   │   └── PointsLog.java
│   └── vo/
│       ├── PointsInfoVO.java
│       └── SigninResultVO.java
├── study/                         # 学习资源模块
│   ├── controller/
│   │   └── StudyResourceController.java
│   ├── service/
│   │   └── StudyResourceService.java
│   ├── mapper/
│   │   └── StudyResourceMapper.java
│   └── entity/
│       └── StudyResource.java
├── admin/                         # 管理后台模块
│   ├── controller/
│   │   ├── AdminUserController.java
│   │   ├── AdminGoodsController.java
│   │   ├── AdminOrderController.java
│   │   ├── AdminPostController.java
│   │   ├── AdminReportController.java
│   │   ├── AdminChatController.java
│   │   └── AdminStatsController.java
│   └── vo/
│       └── AdminStatVO.java
└── service/                       # 通用服务
    └── MinioService.java
```

### 5.2 统一响应格式

```java
public class Result<T> {
    private Integer code;      // 状态码
    private String message;    // 消息
    private T data;           // 数据

    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static Result<?> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }
}
```

**状态码说明**：
| 状态码 | 说明 |
|--------|------|
| 200 | 成功 |
| 400 | 参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器错误 |
| 600 | 业务错误 |

### 5.3 认证机制

项目使用 JWT (JSON Web Token) 进行用户认证：

1. **登录流程**：
   - 用户通过微信登录或账号密码登录
   - 后端验证成功后生成 JWT Token
   - Token 返回给前端，前端存储在本地

2. **请求认证**：
   - 前端在请求头中携带 `Authorization: Bearer <token>`
   - 后端拦截器验证 Token 有效性
   - 验证通过后提取用户信息

3. **Token 配置**：
   - 密钥：`campus_trade_secret_key_2024_campus_trade_secret_key_2024`
   - 过期时间：7 天

---

## 六、API 接口文档

### 6.1 用户模块 (/api/user)

#### 6.1.1 微信登录
- **URL**: `POST /api/user/wxLogin`
- **描述**: 微信小程序登录
- **请求参数**：
```json
{
  "code": "string",      // 微信登录 code
  "nickname": "string",  // 用户昵称
  "avatar": "string",    // 用户头像
  "gender": 0            // 性别
}
```
- **响应数据**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 123456789,
    "nickname": "用户昵称",
    "avatar": "头像URL",
    "phone": "手机号",
    "role": 0,
    "schoolId": "hbeu",
    "token": "jwt_token_string"
  }
}
```

#### 6.1.2 账号密码登录
- **URL**: `POST /api/user/login`
- **请求参数**：
```json
{
  "username": "string",
  "password": "string"
}
```

#### 6.1.3 获取用户信息
- **URL**: `GET /api/user/info`
- **请求头**: `Authorization: Bearer <token>`

#### 6.1.4 根据 ID 获取用户信息
- **URL**: `GET /api/user/info/{userId}`

### 6.2 商品模块 (/api/goods)

#### 6.2.1 发布商品
- **URL**: `POST /api/goods/publish`
- **请求头**: `Authorization: Bearer <token>`
- **请求参数**：
```json
{
  "name": "商品名称",
  "price": 100.00,
  "productDescription": "商品描述",
  "tradeMethod": "当面交易",
  "contactInfo": "联系方式",
  "itemCondition": "9成新",
  "categoryId": "electronics",
  "schoolId": "hbeu",
  "images": "image1.jpg,image2.jpg"
}
```

#### 6.2.2 获取商品列表
- **URL**: `GET /api/goods/list`
- **查询参数**：
  - `page`: 页码 (默认 1)
  - `size`: 每页数量 (默认 10)
  - `categoryId`: 分类 ID
  - `schoolId`: 学校 ID
  - `keyword`: 搜索关键词

#### 6.2.3 获取商品详情
- **URL**: `GET /api/goods/detail/{id}`
- **响应包含**：商品信息、分类名称、学校名称、卖家信息

#### 6.2.4 获取热门商品
- **URL**: `GET /api/goods/hot?limit=10`

#### 6.2.5 获取用户发布的商品
- **URL**: `GET /api/goods/user/{userId}`
- **URL**: `GET /api/goods/my` (当前用户)

#### 6.2.6 上传商品图片
- **URL**: `POST /api/goods/upload`
- **Content-Type**: `multipart/form-data`
- **参数**: `file` - 图片文件

### 6.3 分类模块 (/api/category)

#### 6.3.1 获取分类列表
- **URL**: `GET /api/category/list`

#### 6.3.2 添加分类 (管理员)
- **URL**: `POST /api/category/add`

#### 6.3.3 更新分类 (管理员)
- **URL**: `PUT /api/category/update`

#### 6.3.4 删除分类 (管理员)
- **URL**: `DELETE /api/category/delete/{id}`

### 6.4 收藏模块 (/api/collect)

#### 6.4.1 收藏商品
- **URL**: `POST /api/collect/add?goodsId={goodsId}`

#### 6.4.2 取消收藏
- **URL**: `POST /api/collect/cancel?goodsId={goodsId}`

#### 6.4.3 检查是否已收藏
- **URL**: `GET /api/collect/check?goodsId={goodsId}`

#### 6.4.4 获取收藏列表
- **URL**: `GET /api/collect/list`

### 6.5 评论模块 (/api/comment)

#### 6.5.1 获取商品评论列表
- **URL**: `GET /api/comment/list?goodsId={goodsId}`

#### 6.5.2 添加评论
- **URL**: `POST /api/comment/add`
- **请求参数**：
```json
{
  "goodsId": 123456,
  "content": "评论内容"
}
```

### 6.6 帖子模块 (/api/post)

#### 6.6.1 获取帖子列表
- **URL**: `GET /api/post/list`
- **查询参数**：
  - `page`: 页码
  - `size`: 每页数量
  - `type`: 帖子类型
  - `keyword`: 搜索关键词

#### 6.6.2 获取帖子详情
- **URL**: `GET /api/post/detail/{id}`

#### 6.6.3 发布帖子
- **URL**: `POST /api/post/publish`
- **请求参数**：
```json
{
  "title": "帖子标题",
  "content": "帖子内容",
  "type": 1,
  "schoolId": "hbeu",
  "images": "image1.jpg",
  "location": "图书馆"
}
```

#### 6.6.4 帖子评论
- **URL**: `GET /api/post/comments/{postId}`
- **URL**: `POST /api/post/comment`
- **URL**: `DELETE /api/post/comment/{id}`

#### 6.6.5 帖子收藏
- **URL**: `GET /api/post/collect/check?postId={postId}`
- **URL**: `POST /api/post/collect/add?postId={postId}`
- **URL**: `POST /api/post/collect/cancel?postId={postId}`

### 6.7 聊天模块 (/api/chat)

#### 6.7.1 创建/获取会话
- **URL**: `POST /api/chat/conversation`
- **请求参数**：
```json
{
  "user1Id": 123,
  "user2Id": 456,
  "goodsId": 789
}
```

#### 6.7.2 获取会话列表
- **URL**: `GET /api/chat/conversations/{userId}`

#### 6.7.3 获取会话消息
- **URL**: `GET /api/chat/messages/{conversationId}`

#### 6.7.4 发送消息
- **URL**: `POST /api/chat/send`
- **请求参数**：
```json
{
  "conversationId": 123,
  "senderId": 456,
  "receiverId": 789,
  "content": "消息内容"
}
```

#### 6.7.5 标记已读
- **URL**: `POST /api/chat/read`

#### 6.7.6 获取未读消息数
- **URL**: `GET /api/chat/unread/{userId}`

### 6.8 轮播图模块 (/api/banner)

#### 6.8.1 获取轮播图列表
- **URL**: `GET /api/banner/list`

### 6.9 学校模块 (/api/school)

#### 6.9.1 获取学校列表
- **URL**: `GET /api/school/list`

### 6.10 举报模块 (/api/report)

#### 6.10.1 提交举报
- **URL**: `POST /api/report/add`
- **请求参数**：
```json
{
  "type": 1,
  "targetId": 123,
  "content": "举报原因"
}
```

### 6.11 积分模块 (/api/points)

#### 6.11.1 签到
- **URL**: `POST /api/points/signin`

#### 6.11.2 获取积分信息
- **URL**: `GET /api/points/info`

#### 6.11.3 获取积分排行榜
- **URL**: `GET /api/points/rank`

### 6.12 学习资源模块 (/api/study-resource)

#### 6.12.1 获取资源列表
- **URL**: `GET /api/study-resource/list`
- **查询参数**：`page`, `size`, `keyword`, `category`, `schoolId`

#### 6.12.2 获取资源详情
- **URL**: `GET /api/study-resource/{id}`

#### 6.12.3 添加资源
- **URL**: `POST /api/study-resource`

#### 6.12.4 上传资源文件
- **URL**: `POST /api/study-resource/upload`

#### 6.12.5 获取资源分类
- **URL**: `GET /api/study-resource/categories`
- **返回**：`notes`(课堂笔记), `exam`(考试资料), `textbook`(教材教辅), `course`(网课资源), `software`(软件工具), `other`(其他资源)

### 6.13 管理后台 API (/api/admin)

#### 6.13.1 用户管理
- `GET /api/admin/users` - 获取用户列表
- `POST /api/admin/users/add` - 添加用户
- `PUT /api/admin/users/update` - 更新用户
- `PUT /api/admin/users/{id}/status` - 更新用户状态
- `DELETE /api/admin/users/{id}` - 删除用户

#### 6.13.2 商品管理
- `GET /api/admin/goods` - 获取商品列表
- `PUT /api/admin/goods/{id}/status` - 更新商品状态
- `PUT /api/admin/goods/{id}` - 更新商品
- `DELETE /api/admin/goods/{id}` - 删除商品

#### 6.13.3 订单管理
- `GET /api/admin/orders` - 获取订单列表
- `GET /api/admin/orders/{id}` - 获取订单详情
- `PUT /api/admin/orders/{id}/status` - 更新订单状态
- `DELETE /api/admin/orders/{id}` - 删除订单

#### 6.13.4 帖子管理
- `GET /api/admin/posts` - 获取帖子列表
- `PUT /api/admin/posts/{id}/review` - 审核帖子
- `DELETE /api/admin/posts/{id}` - 删除帖子

#### 6.13.5 举报管理
- `GET /api/admin/reports` - 获取举报列表
- `PUT /api/admin/reports/{id}/handle` - 处理举报
- `DELETE /api/admin/reports/{id}` - 删除举报

#### 6.13.6 聊天记录
- `GET /api/admin/chats` - 获取会话列表
- `GET /api/admin/chat/messages/{id}` - 获取会话消息

#### 6.13.7 数据统计
- `GET /api/admin/stats/dashboard` - 获取仪表盘数据

---

## 七、小程序前端开发

### 7.1 项目结构
```
13/
├── app.js                    # 应用入口
├── app.json                  # 应用配置
├── app.wxss                  # 全局样式
├── project.config.json       # 项目配置
├── sitemap.json              # 站点地图
├── utils/                    # 工具类
│   ├── request.js           # 网络请求封装
│   ├── api.js               # API 接口定义
│   └── util.js              # 通用工具函数
├── pages/                    # 页面
│   ├── index/               # 首页
│   ├── login/               # 登录页
│   ├── goods/               # 商品相关页面
│   │   ├── detail/          # 商品详情
│   │   ├── list/            # 商品列表
│   │   └── publish/         # 商品发布
│   ├── chat/                # 聊天相关页面
│   │   ├── chat.js          # 聊天列表
│   │   └── chat-detail/     # 聊天详情
│   ├── user/                # 用户相关页面
│   │   ├── index/           # 个人中心
│   │   ├── profile/         # 个人资料
│   │   └── my-goods/        # 我的商品
│   ├── post/                # 帖子相关页面
│   │   └── post-detail/     # 帖子详情
│   ├── campus-square/       # 校园广场
│   │   ├── index/           # 广场首页
│   │   └── publish/         # 发布帖子
│   ├── points/              # 积分相关页面
│   │   ├── signin/          # 签到
│   │   └── mall/            # 积分商城
│   ├── study/               # 学习资源
│   │   └── index/           # 资源列表
│   ├── sell/                # 出售相关页面
│   │   ├── idle/            # 闲置出售
│   │   ├── platform/        # 平台出售
│   │   └── consignment/     # 寄售
│   ├── compare/             # 比价页面
│   ├── ai-service/          # AI 服务
│   ├── school-select/       # 学校选择
│   └── wechat-qr/           # 微信二维码
├── images/                   # 图片资源
└── cloudfunctions/           # 云函数
    ├── ai-agent/            # AI Agent
    └── content-moderation/  # 内容审核
```

### 7.2 TabBar 配置
```json
{
  "tabBar": {
    "color": "#999999",
    "selectedColor": "#1E88E5",
    "backgroundColor": "#ffffff",
    "list": [
      {
        "pagePath": "pages/index/index",
        "text": "首页"
      },
      {
        "pagePath": "pages/goods/publish/publish",
        "text": "发布"
      },
      {
        "pagePath": "pages/chat/chat",
        "text": "消息"
      },
      {
        "pagePath": "pages/user/index/index",
        "text": "个人中心"
      }
    ]
  }
}
```

### 7.3 网络请求封装

`utils/request.js`:
```javascript
const BASE_URL = 'http://localhost:8080/api'
const SERVER_BASE_URL = 'http://localhost:8080'

const request = (options) => {
  return new Promise((resolve, reject) => {
    const token = wx.getStorageSync('token')
    
    wx.request({
      url: BASE_URL + options.url,
      method: options.method || 'GET',
      data: options.data || {},
      header: {
        'Content-Type': 'application/json',
        'Authorization': token ? `Bearer ${token}` : ''
      },
      success: (res) => {
        if (res.statusCode === 200) {
          if (res.data.code === 200) {
            resolve(res.data.data)
          } else {
            wx.showToast({
              title: res.data.message || '请求失败',
              icon: 'none'
            })
            reject(res.data)
          }
        } else if (res.statusCode === 401) {
          // Token 过期，跳转登录
          wx.removeStorageSync('token')
          wx.removeStorageSync('userInfo')
          wx.navigateTo({
            url: '/pages/login/login'
          })
          reject(res)
        } else {
          reject(res)
        }
      },
      fail: (err) => {
        wx.showToast({
          title: '网络连接失败',
          icon: 'none'
        })
        reject(err)
      }
    })
  })
}
```

### 7.4 API 接口定义

`utils/api.js`:
```javascript
const { get, post, del } = require('./request')

const userApi = {
  login: (data) => post('/user/login', data),
  wxLogin: (data) => post('/user/wxLogin', data),
  getUserInfo: (userId) => get(userId ? `/user/info/${userId}` : '/user/info'),
}

const goodsApi = {
  getList: (params) => get('/goods/list', params),
  getDetail: (id) => get(`/goods/detail/${id}`),
  publish: (data) => post('/goods/publish', data),
  getHot: (limit) => get('/goods/hot', { limit }),
  getMyGoods: (params) => get('/goods/my', params),
}

const categoryApi = {
  getList: () => get('/category/list'),
}

const schoolApi = {
  getList: () => get('/school/list'),
}

const collectApi = {
  add: (goodsId) => post('/collect/add', { goodsId }),
  cancel: (goodsId) => post('/collect/cancel', { goodsId }),
  getList: () => get('/collect/list'),
  check: (goodsId) => get('/collect/check', { goodsId }),
}

const commentApi = {
  getList: (goodsId) => get('/comment/list', { goodsId }),
  add: (data) => post('/comment/add', data),
}

const bannerApi = {
  getList: () => get('/banner/list'),
}

const postApi = {
  getList: (params) => get('/post/list', params),
  getDetail: (id) => get(`/post/detail/${id}`),
  publish: (data) => post('/post/publish', data),
  getComments: (postId) => get(`/post/comments/${postId}`),
  addComment: (data) => post('/post/comment', data),
}

const reportApi = {
  add: (data) => post('/report/add', data),
}

const pointsApi = {
  signin: () => post('/points/signin'),
  getPointsInfo: () => get('/points/info'),
}

const chatApi = {
  createConversation: (data) => post('/chat/conversation', data),
  getConversations: (userId) => get(`/chat/conversations/${userId}`),
  getMessages: (conversationId) => get(`/chat/messages/${conversationId}`),
  sendMessage: (data) => post('/chat/send', data),
  markAsRead: (data) => post('/chat/read', data),
  getUnreadCount: (userId) => get(`/chat/unread/${userId}`),
}

const studyResourceApi = {
  getList: (params) => get('/study-resource/list', params),
  getDetail: (id) => get(`/study-resource/${id}`),
  add: (data) => post('/study-resource', data),
  getCategories: () => get('/study-resource/categories'),
}

module.exports = {
  userApi, goodsApi, categoryApi, schoolApi, collectApi,
  commentApi, bannerApi, postApi, reportApi, pointsApi,
  chatApi, studyResourceApi
}
```

### 7.5 主要页面功能说明

#### 7.5.1 首页 (pages/index/index)
- 轮播图展示
- 学校切换
- 商品分类导航
- 热门商品推荐
- 搜索功能

#### 7.5.2 商品详情页 (pages/goods/detail/detail)
- 商品图片轮播
- 商品信息展示
- 卖家信息
- 收藏功能
- 评论列表
- 联系卖家

#### 7.5.3 商品发布页 (pages/goods/publish/publish)
- 商品名称、价格输入
- 分类选择
- 成色选择
- 图片上传（最多 5 张）
- 交易方式、联系方式
- 商品描述

#### 7.5.4 聊天列表页 (pages/chat/chat)
- 会话列表展示
- 未读消息提示
- 最后消息预览

#### 7.5.5 聊天详情页 (pages/chat/chat-detail)
- 消息气泡展示
- 文本消息发送
- 消息时间显示

#### 7.5.6 个人中心 (pages/user/index/index)
- 用户信息展示
- 登录/注销
- 我的商品
- 我的收藏
- 积分签到
- 学习资源
- 校园广场
- 设置

#### 7.5.7 校园广场 (pages/campus-square/index)
- 帖子列表
- 分类筛选
- 帖子详情
- 评论互动

#### 7.5.8 积分签到 (pages/points/signin)
- 签到日历
- 连续签到天数
- 积分余额
- 签到按钮

#### 7.5.9 学习资源 (pages/study/index)
- 资源列表
- 分类筛选
- 资源详情
- 下载功能

---

## 八、管理后台开发

### 8.1 项目结构
```
admin/
├── index.html                # 入口 HTML
├── package.json              # 项目配置
├── vite.config.js            # Vite 配置
├── src/
│   ├── main.js              # 应用入口
│   ├── App.vue              # 根组件
│   ├── router/              # 路由配置
│   │   └── index.js
│   ├── stores/              # Pinia 状态管理
│   │   └── user.js
│   ├── api/                 # API 接口
│   │   └── index.js
│   ├── utils/               # 工具类
│   │   └── request.js
│   ├── layout/              # 布局组件
│   │   └── index.vue
│   └── views/               # 页面组件
│       ├── login/           # 登录页
│       ├── dashboard/       # 仪表盘
│       ├── user/            # 用户管理
│       ├── role/            # 角色管理
│       ├── goods/           # 商品管理
│       ├── order/           # 订单管理
│       ├── category/        # 分类管理
│       ├── school/          # 学校管理
│       ├── report/          # 举报管理
│       ├── post/            # 帖子管理
│       ├── banner/          # 轮播图管理
│       ├── points/          # 积分管理
│       ├── chat/            # 聊天记录
│       └── study-resource/  # 学习资源管理
```

### 8.2 路由配置

```javascript
const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '仪表盘', icon: 'Odometer' }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('@/views/user/index.vue'),
        meta: { title: '用户管理', icon: 'User' }
      },
      {
        path: 'roles',
        name: 'Roles',
        component: () => import('@/views/role/index.vue'),
        meta: { title: '角色管理', icon: 'UserFilled' }
      },
      {
        path: 'goods',
        name: 'Goods',
        component: () => import('@/views/goods/index.vue'),
        meta: { title: '商品管理', icon: 'Goods' }
      },
      {
        path: 'orders',
        name: 'Orders',
        component: () => import('@/views/order/index.vue'),
        meta: { title: '订单管理', icon: 'List' }
      },
      {
        path: 'categories',
        name: 'Categories',
        component: () => import('@/views/category/index.vue'),
        meta: { title: '分类管理', icon: 'Menu' }
      },
      {
        path: 'schools',
        name: 'Schools',
        component: () => import('@/views/school/index.vue'),
        meta: { title: '学校管理', icon: 'School' }
      },
      {
        path: 'reports',
        name: 'Reports',
        component: () => import('@/views/report/index.vue'),
        meta: { title: '举报管理', icon: 'Warning' }
      },
      {
        path: 'posts',
        name: 'Posts',
        component: () => import('@/views/post/index.vue'),
        meta: { title: '帖子管理', icon: 'Document' }
      },
      {
        path: 'banners',
        name: 'Banners',
        component: () => import('@/views/banner/index.vue'),
        meta: { title: '轮播图管理', icon: 'Picture' }
      },
      {
        path: 'points',
        name: 'Points',
        component: () => import('@/views/points/index.vue'),
        meta: { title: '积分管理', icon: 'Medal' }
      },
      {
        path: 'chats',
        name: 'Chats',
        component: () => import('@/views/chat/index.vue'),
        meta: { title: '聊天记录', icon: 'ChatDotRound' }
      },
      {
        path: 'study-resources',
        name: 'StudyResources',
        component: () => import('@/views/study-resource/index.vue'),
        meta: { title: '资源管理', icon: 'Reading' }
      }
    ]
  }
]
```

### 8.3 状态管理 (Pinia)

```javascript
// stores/user.js
import { defineStore } from 'pinia'
import { ref } from 'vue'
import request from '@/utils/request'
import router from '@/router'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || '{}'))

  const setToken = (newToken) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  const setUserInfo = (info) => {
    userInfo.value = info
    localStorage.setItem('userInfo', JSON.stringify(info))
  }

  const login = async (loginForm) => {
    try {
      const res = await request({
        url: '/api/user/login',
        method: 'POST',
        data: loginForm
      })
      if (res.code === 200) {
        setToken(res.data.token)
        setUserInfo(res.data)
        return true
      }
      return false
    } catch (error) {
      return false
    }
  }

  const logout = () => {
    token.value = ''
    userInfo.value = {}
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    router.push('/login')
  }

  return { token, userInfo, setToken, setUserInfo, login, logout }
})
```

### 8.4 主要页面功能说明

#### 8.4.1 登录页 (views/login/index.vue)
- 用户名/密码输入
- 默认账号：`admin / 123456`
- 登录验证

#### 8.4.2 仪表盘 (views/dashboard/index.vue)
- 统计数据展示
- 用户数量、商品数量、订单数量、帖子数量
- 今日新增数据
- 订单金额统计

#### 8.4.3 用户管理 (views/user/index.vue)
- 用户列表展示
- 搜索筛选
- 用户状态管理（启用/禁用）
- 用户信息编辑
- 用户删除

#### 8.4.4 商品管理 (views/goods/index.vue)
- 商品列表展示
- 搜索筛选
- 商品状态管理（上架/下架）
- 商品信息编辑
- 商品删除

#### 8.4.5 订单管理 (views/order/index.vue)
- 订单列表展示
- 搜索筛选
- 订单状态管理
- 订单详情查看
- 订单删除

#### 8.4.6 帖子管理 (views/post/index.vue)
- 帖子列表展示
- 搜索筛选
- 帖子审核（通过/拒绝）
- 帖子删除

#### 8.4.7 举报管理 (views/report/index.vue)
- 举报列表展示
- 举报处理
- 举报删除

#### 8.4.8 聊天记录 (views/chat/index.vue)
- 会话列表展示
- 聊天消息查看

#### 8.4.9 学习资源管理 (views/study-resource/index.vue)
- 资源列表展示
- 资源添加/编辑/删除
- 资源状态管理

---

## 九、部署说明

### 9.1 后端部署

#### 9.1.1 打包
```bash
mvn clean package -DskipTests
```

#### 9.1.2 运行
```bash
java -jar target/campus-trade-1.0-SNAPSHOT.jar --spring.profiles.active=prod
```

#### 9.1.3 生产环境配置
编辑 `application-prod.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://your-db-host:3306/campus_trade?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your-db-username
    password: your-db-password
  redis:
    host: your-redis-host
    port: 6379
    password: your-redis-password

server:
  port: 8080
```

### 9.2 小程序部署
1. 修改 `13/utils/request.js` 中的 `BASE_URL` 为生产环境地址
2. 在微信开发者工具中点击"上传"
3. 在微信公众平台提交审核

### 9.3 管理后台部署
```bash
cd admin
npm run build
```
将 `dist/` 目录部署到 Nginx 或其他 Web 服务器。

**Nginx 配置示例**：
```nginx
server {
    listen 80;
    server_name admin.yourdomain.com;

    location / {
        root /path/to/admin/dist;
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }

    location /upload {
        proxy_pass http://localhost:8080;
    }
}
```

---

## 十、常见问题

### 10.1 真机调试报错 ERR_CONNECTION_REFUSED
**原因**：小程序中请求地址为 `localhost`，真机调试时手机无法访问电脑的 `localhost`。

**解决方案**：
1. 获取电脑局域网 IP：`ipconfig` 查看 IPv4 地址
2. 修改 `13/utils/request.js`：
```javascript
const BASE_URL = 'http://你的局域网IP:8080/api'
const SERVER_BASE_URL = 'http://你的局域网IP:8080'
```
3. 确保手机和电脑在同一局域网
4. 确保防火墙放行 8080 端口

### 10.2 数据库连接失败
**检查项**：
1. MySQL 服务是否启动
2. 数据库用户名密码是否正确
3. 数据库名称是否正确
4. 端口是否正确（默认 3306）

### 10.3 文件上传失败
**检查项**：
1. MinIO 服务是否启动
2. MinIO 配置是否正确
3. 上传目录权限是否正确

### 10.4 JWT Token 过期
**说明**：Token 默认有效期为 7 天，过期后需要重新登录。

---

## 十一、开发规范

### 11.1 后端开发规范
1. **命名规范**：
   - 类名：大驼峰 (PascalCase)
   - 方法名、变量名：小驼峰 (camelCase)
   - 常量：全大写下划线分隔 (UPPER_SNAKE_CASE)
   - 数据库表名、字段名：下划线分隔 (snake_case)

2. **分层规范**：
   - Controller：接收请求，参数校验，调用 Service
   - Service：业务逻辑处理
   - Mapper：数据访问层
   - Entity：实体类，对应数据库表
   - VO：视图对象，用于接口返回

3. **响应规范**：
   - 所有接口统一返回 `Result<T>` 格式
   - 成功返回 `Result.success(data)`
   - 失败返回 `Result.error(code, message)`

### 11.2 前端开发规范
1. **文件命名**：
   - 组件：大驼峰 (PascalCase)
   - 页面文件：小写中划线 (kebab-case)
   - 工具函数：小驼峰 (camelCase)

2. **代码风格**：
   - 使用 ES6+ 语法
   - 使用 async/await 处理异步
   - 组件使用 `<script setup>` 语法

---

## 十二、版本历史

| 版本 | 日期 | 更新内容 |
|------|------|----------|
| 1.0.0 | 2024-01 | 初始版本发布 |
| 1.1.0 | 2024-02 | 新增学习资源共享模块 |
| 1.2.0 | 2024-03 | 新增校园广场社交功能 |
| 1.3.0 | 2024-04 | 新增积分签到系统 |
| 1.4.0 | 2024-05 | 新增 AI 服务功能 |

---

**文档维护人**：开发团队  
**最后更新**：2026-05-03
