/*
 Navicat Premium Data Transfer

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80030 (8.0.30)
 Source Host           : localhost:3306
 Source Schema         : campus_course_design

 Target Server Type    : MySQL
 Target Server Version : 80030 (8.0.30)
 File Encoding         : 65001

 Date: 20/12/2025 14:49:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin_register_request
-- ----------------------------
DROP TABLE IF EXISTS `admin_register_request`;
CREATE TABLE `admin_register_request`  (
  `request_id` int NOT NULL AUTO_INCREMENT COMMENT '申请ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '申请用户名',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '申请密码（加密存储）',
  `real_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '申请人真实姓名',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '申请理由/说明',
  `status` tinyint NOT NULL DEFAULT 0 COMMENT '申请状态：0=待审核，1=已通过，2=已拒绝',
  `review_admin_id` int NULL DEFAULT NULL COMMENT '审核管理员ID',
  `review_comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `request_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`request_id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_review_admin`(`review_admin_id` ASC) USING BTREE,
  INDEX `idx_request_time`(`request_time` ASC) USING BTREE,
  CONSTRAINT `admin_register_request_ibfk_1` FOREIGN KEY (`review_admin_id`) REFERENCES `sys_admin` (`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员注册申请表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admin_register_request
-- ----------------------------
INSERT INTO `admin_register_request` VALUES (1, '雅虎虎', '$2a$10$d00uKdQkIxXQ3nuwyeA8.etTuwn4cD1fJCs3PhasImQ8vE/FZLOPq', '李玉航', '111111', '111111@111', '我就是相当管理员', 1, 1, '', '2025-11-10 18:53:12', '2025-11-10 18:53:31', '2025-11-10 18:53:31');

-- ----------------------------
-- Table structure for cd_file_submit
-- ----------------------------
DROP TABLE IF EXISTS `cd_file_submit`;
CREATE TABLE `cd_file_submit`  (
  `file_id` int NOT NULL AUTO_INCREMENT COMMENT '文件提交记录ID',
  `team_id` int NOT NULL COMMENT '小组ID',
  `cd_id` int NOT NULL COMMENT '课题ID',
  `file_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件名',
  `file_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件存储路径',
  `file_size` decimal(10, 2) NULL DEFAULT NULL COMMENT '文件大小（MB）',
  `file_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件类型（如pdf、doc）',
  `submit_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
  `audit_admin_id` int NULL DEFAULT NULL COMMENT '审核管理员ID',
  `audit_status` tinyint NOT NULL DEFAULT 0 COMMENT '审核状态：0=未审核，1=审核通过，2=审核驳回',
  `audit_remark` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `audit_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  PRIMARY KEY (`file_id`) USING BTREE,
  INDEX `idx_team`(`team_id` ASC) USING BTREE,
  INDEX `idx_cd`(`cd_id` ASC) USING BTREE,
  INDEX `idx_audit_admin`(`audit_admin_id` ASC) USING BTREE,
  INDEX `idx_audit_status`(`audit_status` ASC) USING BTREE,
  CONSTRAINT `cd_file_submit_ibfk_1` FOREIGN KEY (`team_id`) REFERENCES `team` (`team_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `cd_file_submit_ibfk_2` FOREIGN KEY (`cd_id`) REFERENCES `course_design` (`cd_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `cd_file_submit_ibfk_3` FOREIGN KEY (`audit_admin_id`) REFERENCES `sys_admin` (`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课程设计文件提交记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cd_file_submit
-- ----------------------------
INSERT INTO `cd_file_submit` VALUES (8, 5, 2, '20251121_140647_3f111ba850804029a6daffb676ae6a96.docx', 'D:\\wuhu\\校园课程设计管理系统\\school\\.\\uploads\\team_5\\cd_2\\2025\\11\\21\\20251121_140647_3f111ba850804029a6daffb676ae6a96.docx', 0.01, 'docx', '2025-11-21 14:06:47', NULL, 0, NULL, NULL);

-- ----------------------------
-- Table structure for course_design
-- ----------------------------
DROP TABLE IF EXISTS `course_design`;
CREATE TABLE `course_design`  (
  `cd_id` int NOT NULL AUTO_INCREMENT COMMENT '课题ID',
  `cd_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '课题名称',
  `cd_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '课题描述',
  `cd_requirement` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '课题要求',
  `difficulty_level` tinyint NOT NULL DEFAULT 2 COMMENT '难度等级：1=简单，2=中等，3=困难',
  `max_student_num` int NOT NULL DEFAULT 5 COMMENT '最大选课人数',
  `guide_teacher_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '指导教师工号',
  `create_admin_id` int NOT NULL COMMENT '创建管理员ID',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=开放选课，2=选课结束，0=禁用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`cd_id`) USING BTREE,
  INDEX `idx_guide_teacher`(`guide_teacher_id` ASC) USING BTREE,
  INDEX `idx_create_admin`(`create_admin_id` ASC) USING BTREE,
  CONSTRAINT `course_design_ibfk_1` FOREIGN KEY (`guide_teacher_id`) REFERENCES `teacher` (`teacher_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `course_design_ibfk_2` FOREIGN KEY (`create_admin_id`) REFERENCES `sys_admin` (`id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课程设计课题表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of course_design
-- ----------------------------
INSERT INTO `course_design` VALUES (1, '基础算法实现', '经典排序/查找算法的代码实现与优化', '掌握算法原理，代码无BUG，输出稳定', 2, 5, NULL, 1, 1, '2025-12-19 22:48:34', '2025-12-19 22:48:34');
INSERT INTO `course_design` VALUES (2, '测试课题1', '这是一个测试课题', '完成基本功能', 2, 5, NULL, 1, 1, '2025-11-21 13:53:47', '2025-11-21 13:53:47');
INSERT INTO `course_design` VALUES (3, '校园图书管理系统', '实现图书借阅、归还、查询等核心功能', '完成增删改查，支持模糊查询', 3, 5, NULL, 1, 1, '2025-12-19 22:45:34', '2025-12-19 22:45:34');
INSERT INTO `course_design` VALUES (4, '电商购物车模块', '模拟电商平台购物车的添加/删除/结算功能', '数据持久化，计算价格无误差', 2, 5, NULL, 1, 1, '2025-12-19 22:46:33', '2025-12-19 22:46:33');
INSERT INTO `course_design` VALUES (5, '学生成绩分析系统', '统计分析学生成绩，生成可视化报表', '支持多维度筛选，导出Excel报表', 2, 5, NULL, 2, 1, '2025-12-19 22:48:22', '2025-12-19 22:48:22');
INSERT INTO `course_design` VALUES (6, '个人博客网站开发', '搭建简易博客，支持文章发布/评论/分类', '前端页面美观，后端接口稳定', 3, 5, NULL, 2, 1, '2025-12-19 22:48:22', '2025-12-19 22:48:47');
INSERT INTO `course_design` VALUES (7, '停车场计费系统', '模拟停车场入场、离场、费用计算逻辑', '按时间精准计费，支持不同车型定价', 2, 5, NULL, 1, 1, '2025-12-19 22:47:55', '2025-12-19 22:47:55');
INSERT INTO `course_design` VALUES (8, '人脸识别打卡系统', '基于OpenCV实现简易人脸识别考勤功能', '识别准确率≥80%，记录打卡时间', 2, 5, NULL, 1, 1, '2025-12-19 22:47:55', '2025-12-19 22:47:55');
INSERT INTO `course_design` VALUES (9, '天气预报爬虫', '爬取第三方天气接口，展示未来7天天气', '数据实时更新，处理接口异常情况', 2, 5, NULL, 2, 1, '2025-12-19 22:47:55', '2025-12-19 22:47:55');
INSERT INTO `course_design` VALUES (10, '小游戏：贪吃蛇', '开发经典贪吃蛇游戏，支持键盘控制', '碰撞检测准确，计分功能正常', 2, 5, NULL, 1, 1, '2025-12-19 22:47:55', '2025-12-19 22:47:55');
INSERT INTO `course_design` VALUES (11, '校园二手交易平台', '搭建校园内二手物品交易的线上平台，支持发布、询价、成交管理', '实现用户身份验证，交易记录可追溯，界面适配移动端', 2, 5, '233332323', 1, 1, '2025-12-19 22:49:40', '2025-12-19 22:54:14');
INSERT INTO `course_design` VALUES (12, '在线考试系统', '开发简易在线考试平台，支持单选题/多选题/判断题，自动判分', '限时答题，成绩自动统计，支持导出考生成绩表', 2, 5, NULL, 2, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (13, '健身房管理系统', '模拟健身房会员管理、课程预约、器材维护记录功能', '会员充值/扣费逻辑准确，课程预约冲突检测', 2, 5, NULL, 1, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (14, '图片压缩工具', '基于Python实现图片批量压缩，支持自定义压缩质量和格式', '兼容JPG/PNG格式，压缩后画质无明显失真', 2, 5, NULL, 2, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (15, '校园导航小程序', '针对校园场景开发导航工具，标注教学楼、食堂、宿舍等位置', '定位误差≤5米，支持路线规划和语音提示', 2, 5, NULL, 1, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (16, '文本相似度分析工具', '实现文本之间相似度计算，支持中英文文本对比', '采用TF-IDF算法，相似度结果精准，输出可视化对比报告', 2, 5, NULL, 2, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (17, '食堂消费统计系统', '统计食堂各窗口消费数据，分析热门菜品和消费高峰时段', '按日/周/月生成统计报表，支持数据可视化展示', 2, 5, NULL, 1, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (18, '小游戏：俄罗斯方块', '开发经典俄罗斯方块游戏，支持难度调节和计分', '方块旋转/移动流畅，游戏结束判定准确，记录最高分', 2, 5, NULL, 2, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (19, '教师工作量统计系统', '统计教师授课、备课、批改作业等工作量，自动核算绩效', '支持自定义工作量核算规则，数据可导入导出', 2, 5, NULL, 1, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');
INSERT INTO `course_design` VALUES (20, '音乐播放器', '开发简易本地音乐播放器，支持播放/暂停/切歌/歌词同步', '兼容主流音频格式，歌词精准同步，记忆播放进度', 2, 5, NULL, 2, 1, '2025-12-19 22:49:40', '2025-12-19 22:49:40');

-- ----------------------------
-- Table structure for student
-- ----------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student`  (
  `student_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学生学号',
  `real_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学生真实姓名',
  `gender` tinyint NOT NULL DEFAULT 0 COMMENT '性别：0=未知，1=男，2=女',
  `grade` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '年级',
  `major` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '专业',
  `class` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '班级',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=注销',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`student_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学生信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of student
-- ----------------------------
INSERT INTO `student` VALUES ('1212123', 'Jesse Wells', 1, '23003级', '计算机科学', '软件23005', '9550-6284', 'weljess@gmail.com', 0, '2021-03-14 16:21:51', '2025-12-19 23:35:16');
INSERT INTO `student` VALUES ('2021001', 'Test Student 1', 1, '2021级', 'Computer Science', '软件23005-1', '13800000001', 'student1@test.com', 1, '2025-11-21 14:18:20', '2025-12-19 22:36:27');
INSERT INTO `student` VALUES ('2021002', 'Test Student 2', 2, '2021级', 'Computer Science', '软件23005-2', '13800000002', 'student2@test.com', 1, '2025-11-21 14:18:20', '2025-12-19 22:36:32');
INSERT INTO `student` VALUES ('2021003', 'Test Student 3', 1, '2021级', 'Software Engineering', '软件23005-1', '13800000003', 'student3@test.com', 1, '2025-11-21 14:18:20', '2025-12-19 22:36:38');
INSERT INTO `student` VALUES ('222323', 'Zhao Zhiyuan', 1, '23003级', 'ycWQ7CJbnA', '软件23005', '7302-2224', 'zhzhao@icloud.com', 0, '2007-06-14 09:20:39', '2025-12-19 22:36:40');
INSERT INTO `student` VALUES ('23001020301', '大杨', 1, '23003级', '软件工程', '3', '13399993322', 'tynr712336@hotmail.com', 1, '2025-12-19 23:05:22', '2025-12-19 23:05:22');
INSERT INTO `student` VALUES ('23001020304', '李峻博', 1, '2023级', '软件工程', '软件23003', '13624984765', 'ljb13369904480@163.com', 1, '2025-11-10 18:36:26', '2025-12-19 22:35:54');
INSERT INTO `student` VALUES ('23001020315', '王圳', 1, '2023级', '软件工程', '软件23003', '13399993333', 'tynr7336@hotmail.com', 1, '2025-12-19 21:33:37', '2025-12-19 22:36:00');
INSERT INTO `student` VALUES ('23001020316', 'Nakajima Hikari', 2, '2023级', 'Computer Science', '软件23005', '5621-7066', 'nakajimahika@outlook.com', 1, '2024-03-15 04:31:27', '2025-12-19 22:35:56');
INSERT INTO `student` VALUES ('23001020317', 'Antonio Ryan', 2, '2023级', '计算机科学', '软件23008', '9890-3120', 'ranto310@mail.com', 1, '2016-12-30 03:50:15', '2025-12-19 22:36:15');
INSERT INTO `student` VALUES ('23001020318', 'Cindy Thomas', 1, '2023级', '软件工程', '软件23009', '8824-3587', 'cindytho1@icloud.com', 1, '2018-10-06 23:25:03', '2025-12-19 22:36:18');
INSERT INTO `student` VALUES ('23001020319', 'Marcus Vasquez', 2, '2023级', '软件工程', '软件23010', '4555-3140', 'vasquezmarcus@icloud.com', 0, '2009-12-21 14:08:25', '2025-12-19 22:36:19');
INSERT INTO `student` VALUES ('23001020320', 'Peng Xiaoming', 2, '2023级', '软件工程', '软件23033', '5577-1890', 'xiaomingpen927@outlook.com', 1, '2016-11-14 10:25:38', '2025-12-19 22:36:21');
INSERT INTO `student` VALUES ('23001020321', 'Ann Jenkins', 2, '2023级', '计算机科学', '软件23005', '2388-0226', 'jenkinsann@gmail.com', 0, '2021-06-11 03:25:54', '2025-12-20 13:35:30');
INSERT INTO `student` VALUES ('23001020322', 'Victoria Torres', 1, '2023级', '计算机科学', '软件23005', '3292-8905', 'victotorres@outlook.com', 1, '2003-02-26 09:25:43', '2025-12-19 22:36:23');
INSERT INTO `student` VALUES ('23001020399', '小杨', 1, '23003级', '计算机科学', '软件23005', '1339323233', 'jasasann@gmail.com', 1, '2025-12-20 13:39:49', '2025-12-20 13:39:49');
INSERT INTO `student` VALUES ('2323232', 'Emma Soto', 2, '23003级', 'MxxwCw85FC', '软件23005', '6308-9396', 'sotoemma@hotmail.com', 0, '2007-01-05 07:18:25', '2025-12-19 22:36:41');

-- ----------------------------
-- Table structure for student_cd_selection
-- ----------------------------
DROP TABLE IF EXISTS `student_cd_selection`;
CREATE TABLE `student_cd_selection`  (
  `selection_id` int NOT NULL AUTO_INCREMENT COMMENT '选题记录ID',
  `student_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学生学号',
  `cd_id` int NOT NULL COMMENT '课题ID',
  `submit_status` tinyint NOT NULL DEFAULT 0 COMMENT '提交状态：0=未提交，1=已提交，2=已审核',
  `score` decimal(5, 1) NULL DEFAULT NULL COMMENT '成绩',
  `comment` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '评语',
  `update_admin_id` int NULL DEFAULT NULL COMMENT '最后更新管理员ID',
  `selection_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '选题时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`selection_id`) USING BTREE,
  UNIQUE INDEX `uk_student_cd`(`student_id` ASC, `cd_id` ASC) USING BTREE,
  INDEX `idx_student`(`student_id` ASC) USING BTREE,
  INDEX `idx_cd`(`cd_id` ASC) USING BTREE,
  INDEX `idx_update_admin`(`update_admin_id` ASC) USING BTREE,
  CONSTRAINT `student_cd_selection_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `student` (`student_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `student_cd_selection_ibfk_2` FOREIGN KEY (`cd_id`) REFERENCES `course_design` (`cd_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `student_cd_selection_ibfk_3` FOREIGN KEY (`update_admin_id`) REFERENCES `sys_admin` (`id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学生选题关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of student_cd_selection
-- ----------------------------
INSERT INTO `student_cd_selection` VALUES (11, '2021002', 15, 1, 60.0, 'wewewewe', 1, '2025-12-19 23:30:08', '2025-12-19 23:30:08');
INSERT INTO `student_cd_selection` VALUES (12, '23001020304', 20, 1, 70.0, '这个设计不错', 1, '2025-12-20 12:29:01', '2025-12-20 12:29:01');
INSERT INTO `student_cd_selection` VALUES (13, '23001020320', 3, 2, 60.0, '一般', 1, '2025-12-20 13:50:33', '2025-12-20 13:50:59');

-- ----------------------------
-- Table structure for sys_admin
-- ----------------------------
DROP TABLE IF EXISTS `sys_admin`;
CREATE TABLE `sys_admin`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登录用户名',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登录密码（加密存储）',
  `real_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '管理员真实姓名',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=启用，0=禁用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员账号表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_admin
-- ----------------------------
INSERT INTO `sys_admin` VALUES (1, 'admin', 'admin', '系统管理员', NULL, NULL, 1, '2025-11-10 18:15:22', '2025-11-10 18:15:22');
INSERT INTO `sys_admin` VALUES (2, '雅虎虎', '$2a$10$d00uKdQkIxXQ3nuwyeA8.etTuwn4cD1fJCs3PhasImQ8vE/FZLOPq', '李玉航', '111111', '111111@111', 1, '2025-11-10 18:53:31', '2025-11-10 18:53:31');

-- ----------------------------
-- Table structure for teacher
-- ----------------------------
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher`  (
  `teacher_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '教师工号',
  `real_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '教师真实姓名',
  `gender` tinyint NOT NULL DEFAULT 0 COMMENT '性别：0=未知，1=男，2=女',
  `department` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '所属院系',
  `title` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '职称',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=注销',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`teacher_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教师信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of teacher
-- ----------------------------
INSERT INTO `teacher` VALUES ('123', '安徒生丢失的童话', 1, '计算机', '老师', '13624984765', 'ljb13369904480@163.com', 1, '2025-11-21 13:54:31', '2025-11-21 13:54:31');
INSERT INTO `teacher` VALUES ('233332323', '王圳', 1, '计算机学院', '讲师', '13399993333', 'tynr7336@hotmail.com', 1, '2025-12-19 22:53:44', '2025-12-19 22:53:44');

-- ----------------------------
-- Table structure for team
-- ----------------------------
DROP TABLE IF EXISTS `team`;
CREATE TABLE `team`  (
  `team_id` int NOT NULL AUTO_INCREMENT COMMENT '小组ID',
  `team_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '默认小组' COMMENT '小组名称',
  `leader_student_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '组长学号',
  `max_member_num` int NOT NULL DEFAULT 3 COMMENT '最大成员数（默认3人以内）',
  `current_member_num` int NOT NULL DEFAULT 1 COMMENT '当前成员数',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=正常，0=解散',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
  PRIMARY KEY (`team_id`) USING BTREE,
  INDEX `idx_leader`(`leader_student_id` ASC) USING BTREE,
  CONSTRAINT `team_ibfk_1` FOREIGN KEY (`leader_student_id`) REFERENCES `student` (`student_id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学生小组表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of team
-- ----------------------------
INSERT INTO `team` VALUES (5, '测试小组1', '23001020304', 3, 1, 1, '2025-11-21 13:52:21', '2025-11-21 13:52:21');
INSERT INTO `team` VALUES (6, '测试小组2', '23001020320', 3, 2, 1, '2025-11-21 13:53:47', '2025-12-20 12:29:48');
INSERT INTO `team` VALUES (12, '芜湖', '2021002', 3, 1, 1, '2025-11-21 14:21:49', '2025-11-21 14:21:49');
INSERT INTO `team` VALUES (15, '软件23003-1', '23001020318', 3, 1, 0, '2025-12-19 23:21:25', '2025-12-19 23:21:39');

-- ----------------------------
-- Table structure for team_member
-- ----------------------------
DROP TABLE IF EXISTS `team_member`;
CREATE TABLE `team_member`  (
  `member_id` int NOT NULL AUTO_INCREMENT COMMENT '成员记录ID',
  `team_id` int NOT NULL COMMENT '小组ID',
  `student_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学生学号',
  `join_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
  PRIMARY KEY (`member_id`) USING BTREE,
  UNIQUE INDEX `uk_student_team`(`student_id` ASC) USING BTREE COMMENT '1个学生仅能加入1个小组',
  INDEX `idx_team`(`team_id` ASC) USING BTREE,
  INDEX `idx_student`(`student_id` ASC) USING BTREE,
  CONSTRAINT `team_member_ibfk_1` FOREIGN KEY (`team_id`) REFERENCES `team` (`team_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `team_member_ibfk_2` FOREIGN KEY (`student_id`) REFERENCES `student` (`student_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '小组成员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of team_member
-- ----------------------------
INSERT INTO `team_member` VALUES (1, 12, '2021002', '2025-11-21 14:21:49');
INSERT INTO `team_member` VALUES (4, 6, '23001020316', '2025-12-19 22:56:24');
INSERT INTO `team_member` VALUES (5, 6, '23001020317', '2025-12-19 22:56:33');
INSERT INTO `team_member` VALUES (7, 15, '23001020318', '2025-12-19 23:21:25');

SET FOREIGN_KEY_CHECKS = 1;
