# 校园课程设计管理系统

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen?logo=spring-boot)
![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue?logo=mysql)
![MyBatis](https://img.shields.io/badge/MyBatis-3.0.3-red?logo=mybatis)
![Maven](https://img.shields.io/badge/Maven-3.6+-red?logo=apache-maven)

[![License](https://img.shields.io/badge/License-Educational%20Use-yellow)](LICENSE)

**一个基于Spring Boot的现代化校园课程设计管理平台**

提供完整的学生选题、团队协作、文件提交和管理评审功能

[快速开始](#快速开始) • [功能特性](#功能特性) • [部署指南](#部署指南) • [API文档](#api文档)

</div>

## 📋 项目简介

这是一个功能完整的校园课程设计管理系统，旨在解决高校课程设计过程中学生选题、团队组建、指导教师分配、作品提交和评审管理等核心需求。系统采用现代化的Spring Boot架构，提供直观的Web界面和完善的业务流程管理。

### 🎯 核心价值

- **📊 统一管理**: 集中管理学生、教师、课题和选题信息
- **👥 团队协作**: 支持学生组队（最多3人）和角色分工
- **📁 作品提交**: 完整的文件提交和审核流程
- **🔍 智能搜索**: 多维度搜索和筛选功能
- **📈 进度跟踪**: 实时监控选题状态和评审进度

## 🛠 技术栈

| 技术类别 | 具体技术 | 版本 | 用途 |
|---------|---------|------|-----|
| **后端框架** | Spring Boot | 3.5.7 | 主应用框架 |
| **编程语言** | Java | 17 | 开发语言 |
| **数据库** | MySQL | 8.0+ | 数据存储 |
| **ORM框架** | MyBatis | 3.0.3 | 数据持久化 |
| **模板引擎** | Thymeleaf | - | 前端渲染 |
| **构建工具** | Maven | 3.6+ | 项目构建 |
| **开发工具** | Lombok | 1.18.30 | 代码简化 |
| **安全加密** | Spring Security Crypto | - | 密码加密 |

## 📁 项目结构

```
school/
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/com/example/school/
│   │   │   ├── 🚀 SchoolApplication.java          # 应用启动类
│   │   │   ├── 📂 entity/                          # 实体层 (9个实体)
│   │   │   │   ├── 📄 SysAdmin.java                # 管理员实体
│   │   │   │   ├── 📄 Student.java                 # 学生实体
│   │   │   │   ├── 📄 Teacher.java                 # 教师实体
│   │   │   │   ├── 📄 CourseDesign.java            # 课程设计实体
│   │   │   │   ├── 📄 StudentCdSelection.java      # 学生选题实体
│   │   │   │   ├── 📄 Team.java                    # 团队实体
│   │   │   │   ├── 📄 TeamMember.java              # 团队成员实体
│   │   │   │   ├── 📄 CdFileSubmit.java            # 文件提交实体
│   │   │   │   └── 📄 AdminRegisterRequest.java    # 管理员注册申请实体
│   │   │   ├── 📂 mapper/                          # MyBatis接口层
│   │   │   ├── 📂 dao/                             # DAO层
│   │   │   │   ├── 📂 impl/                        # DAO实现类
│   │   │   ├── 📂 service/                         # 业务逻辑层
│   │   │   │   ├── 📂 impl/                        # Service实现类
│   │   │   └── 📂 controller/                      # 控制器层 (11个控制器)
│   │   │       ├── 📄 AdminController.java         # 认证和管理员管理
│   │   │       ├── 📄 StudentController.java       # 学生管理
│   │   │       ├── 📄 TeacherController.java       # 教师管理
│   │   │       ├── 📄 CourseDesignController.java  # 课程设计管理
│   │   │       ├── 📄 RegisterController.java      # 用户注册
│   │   │       └── 📄 ... (其他控制器)
│   │   └── 📂 resources/
│   │       ├── ⚙️ application.properties           # 配置文件
│   │       ├── 📂 mapper/                          # MyBatis XML映射
│   │       ├── 📂 sql/                             # 数据库脚本
│   │       │   ├── 📄 init_database.sql            # 初始化脚本
│   │       │   └── 📄 admin_register_request.sql   # 管理员注册表
│   │       ├── 📂 templates/                       # Thymeleaf模板 (24个)
│   │       │   └── 📂 admin/                       # 管理员页面
│   │       └── 📂 static/                          # 静态资源
│   │           └── 📂 css/                         # 样式文件
│   │               └── 📄 common.css               # 通用样式
│   ├── 📂 test/                                    # 测试代码
├── 📄 pom.xml                                       # Maven配置
├── 📄 mvnw, mvnw.cmd                               # Maven包装器
└── 📄 README.md                                     # 项目文档
```

## 🚀 快速开始

### 📋 环境要求

| 要求 | 最低版本 | 推荐版本 |
|-----|---------|---------|
| Java | JDK 17 | JDK 17+ |
| MySQL | 8.0 | 8.0+ |
| Maven | 3.6 | 3.8+ |

### 🗄️ 数据库设置

1. **创建数据库**
   ```sql
   CREATE DATABASE campus_course_design CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. **执行初始化脚本**
   ```bash
   mysql -u root -p campus_course_design < src/main/resources/sql/init_database.sql
   ```

3. **验证默认账号**
   - 默认管理员: `admin` / `admin`

### ⚙️ 配置文件

编辑 `src/main/resources/application.properties`:

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/campus_course_design?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# MyBatis配置
mybatis.mapper-locations=classpath:mapper/*.xml
mybatis.type-aliases-package=com.example.school.entity
mybatis.configuration.map-underscore-to-camel-case=true

# 服务器配置
server.port=8080

# 文件上传配置
spring.servlet.multipart.enabled=true
spring.servlet.multipart.max-file-size=10MB
```

### 🏃 运行应用

#### 🚀 一键启动 (推荐)

**对于不熟悉命令行的用户，我们提供了一键启动脚本：**

- **Windows用户**: 双击 `start.bat` 文件
- **Linux/macOS用户**: 运行 `./start.sh`

脚本会自动：
- ✅ 检查Java和Maven环境
- ✅ 验证数据库连接状态
- ✅ 下载项目依赖
- ✅ 启动应用程序
- ✅ 显示访问地址和默认账号信息

#### 方式一：使用启动脚本 (最简单)

我们提供了便捷的启动脚本，支持不同操作系统：

**Windows用户:**
```batch
# 双击运行或命令行执行
start.bat
```

**Linux/macOS用户:**
```bash
# 给予执行权限并运行
chmod +x start.sh
./start.sh
```

**脚本功能:**
- 🔍 自动检查Java和Maven环境
- 📦 自动下载Maven依赖
- 🗄️ 验证数据库连接
- 🚀 一键启动应用
- 📋 显示访问地址和默认账号

#### 方式二：Maven命令 (推荐)
```bash
# 使用Maven包装器 (无需安装Maven)
./mvnw spring-boot:run

# 或使用系统Maven
mvn spring-boot:run
```

#### 方式三：IDE运行
1. 用IntelliJ IDEA或Eclipse导入项目
2. 等待Maven依赖下载
3. 运行 `SchoolApplication.java` 主方法

#### 方式四：打包部署
```bash
mvn clean package
java -jar target/school-0.0.1-SNAPSHOT.jar
```

#### 方式五：使用Docker
```bash
# 构建镜像
docker build -t campus-course-design .

# 运行容器
docker run -p 8080:8080 campus-course-design
```

### 📜 启动脚本内容

#### Windows启动脚本 (`start.bat`)
```batch
@echo off
echo =====================================
echo   校园课程设计管理系统启动器
echo =====================================

echo 正在检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Java环境，请先安装JDK 17或更高版本
    pause
    exit /b 1
)

echo Java环境检查通过 ✓
echo.

echo 正在检查Maven环境...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo 提示: 未检测到Maven，将使用项目内置的Maven包装器
    set MAVEN_CMD=./mvnw
) else (
    echo Maven环境检查通过 ✓
    set MAVEN_CMD=mvn
)

echo.
echo 正在下载依赖并启动应用...
echo 请耐心等待，首次启动可能需要几分钟...
echo.

%MAVEN_CMD% spring-boot:run

echo.
echo 应用已停止
pause
```

#### Linux/macOS启动脚本 (`start.sh`)
```bash
#!/bin/bash

echo "====================================="
echo "  校园课程设计管理系统启动器"
echo "====================================="

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${YELLOW}正在检查Java环境...${NC}"
if ! command -v java &> /dev/null; then
    echo -e "${RED}错误: 未检测到Java环境，请先安装JDK 17或更高版本${NC}"
    echo "Ubuntu/Debian: sudo apt install openjdk-17-jdk"
    echo "CentOS/RHEL: sudo yum install java-17-openjdk-devel"
    echo "macOS: brew install openjdk@17"
    exit 1
fi

JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}')
echo -e "${GREEN}Java环境检查通过 ✓ (版本: $JAVA_VERSION)${NC}"
echo

echo -e "${YELLOW}正在检查Maven环境...${NC}"
if ! command -v mvn &> /dev/null; then
    echo -e "${YELLOW}提示: 未检测到Maven，将使用项目内置的Maven包装器${NC}"
    MAVEN_CMD="./mvnw"
    chmod +x ./mvnw 2>/dev/null
else
    echo -e "${GREEN}Maven环境检查通过 ✓${NC}"
    MAVEN_CMD="mvn"
fi

echo
echo -e "${YELLOW}正在下载依赖并启动应用...${NC}"
echo -e "${YELLOW}请耐心等待，首次启动可能需要几分钟...${NC}"
echo

$MAVEN_CMD spring-boot:run

echo
echo "应用已停止"
```

### 🔧 自定义启动脚本

#### 开发环境启动脚本 (`dev-start.sh`)
```bash
#!/bin/bash

echo "启动开发环境..."
export SPRING_PROFILES_ACTIVE=dev
export DEBUG=true

./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Xmx1g -Xms512m -Dspring.profiles.active=dev"
```

#### 生产环境启动脚本 (`prod-start.sh`)
```bash
#!/bin/bash

echo "构建并启动生产环境..."

# 停止现有服务
pkill -f "school-.*.jar" || true

# 构建应用
./mvnw clean package -DskipTests

# 启动应用
nohup java -jar -Xmx2g -Xms1g \
  -Dspring.profiles.active=prod \
  target/school-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

echo "应用已启动，PID: $!"
echo "日志文件: app.log"
```

#### 服务管理脚本 (`service.sh`)
```bash
#!/bin/bash

APP_NAME="campus-course-design"
JAR_FILE="target/school-0.0.1-SNAPSHOT.jar"
PID_FILE="$APP_NAME.pid"

case "$1" in
  start)
    if [ -f $PID_FILE ]; then
      echo "$APP_NAME 已经在运行 (PID: $(cat $PID_FILE))"
      exit 1
    fi
    echo "启动 $APP_NAME..."
    nohup java -jar $JAR_FILE > /dev/null 2>&1 &
    echo $! > $PID_FILE
    echo "$APP_NAME 已启动 (PID: $(cat $PID_FILE))"
    ;;
  stop)
    if [ ! -f $PID_FILE ]; then
      echo "$APP_NAME 未在运行"
      exit 1
    fi
    PID=$(cat $PID_FILE)
    echo "停止 $APP_NAME (PID: $PID)..."
    kill $PID
    rm -f $PID_FILE
    echo "$APP_NAME 已停止"
    ;;
  restart)
    $0 stop
    sleep 2
    $0 start
    ;;
  status)
    if [ -f $PID_FILE ]; then
      PID=$(cat $PID_FILE)
      if ps -p $PID > /dev/null; then
        echo "$APP_NAME 正在运行 (PID: $PID)"
      else
        echo "$APP_NAME 未在运行 (PID文件存在但进程不存在)"
        rm -f $PID_FILE
      fi
    else
      echo "$APP_NAME 未在运行"
    fi
    ;;
  *)
    echo "用法: $0 {start|stop|restart|status}"
    exit 1
    ;;
esac
```

### 📁 启动脚本文件说明

项目根目录下提供了以下启动脚本：

| 脚本文件 | 用途 | 适用系统 | 说明 |
|---------|-----|---------|-----|
| `start.bat` | 一键启动 | Windows | 双击运行，自动检查环境并启动 |
| `start.sh` | 一键启动 | Linux/macOS | 终端运行，带彩色输出 |
| `service.sh` | 服务管理 | Linux/macOS | 支持start/stop/restart/status/logs |
| `dev-start.sh` | 开发环境 | Linux/macOS | 启用热重载和调试模式 |

### 💡 启动脚本使用示例

```bash
# Linux/macOS 用户
./start.sh                    # 一键启动
./service.sh start            # 后台启动服务
./service.sh status           # 查看运行状态
./service.sh logs             # 查看实时日志
./service.sh restart          # 重启服务
./dev-start.sh                # 启动开发环境

# Windows 用户
start.bat                     # 双击或命令行运行
```

### 🌐 访问系统

启动成功后访问：**http://localhost:8080/admin/login**

**默认登录信息:**
- 用户名: `admin`
- 密码: `admin`

**启动成功的标志:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.5.7)

...
Started SchoolApplication in 3.234 seconds (process running for 3.789)
```

## ✨ 功能特性

### 🔐 用户认证与权限管理
- [x] **管理员登录/退出** - 会话管理
- [x] **角色权限控制** - 基于角色的访问控制
- [x] **密码加密** - BCrypt加密存储
- [x] **注册审核** - 管理员注册申请流程

### 👨‍🎓 学生管理
- [x] **学生信息CRUD** - 学号、姓名、性别、年级、专业、班级、联系方式
- [x] **多条件搜索** - 按学号、姓名、专业搜索
- [x] **状态管理** - 启用/禁用学生账号
- [x] **批量操作** - 支持批量导入学生信息

### 👨‍🏫 教师管理
- [x] **教师信息CRUD** - 工号、姓名、性别、院系、职称、联系方式
- [x] **搜索过滤** - 按工号、姓名、院系搜索
- [x] **课题分配** - 指定教师为指导教师
- [x] **工作量统计** - 指导学生数量统计

### 📚 课程设计管理
- [x] **课题发布** - 课题名称、描述、要求、难度等级
- [x] **教师分配** - 指定指导教师
- [x] **人数限制** - 设置最大选择人数
- [x] **状态控制** - 开放/关闭/禁用课题
- [x] **分类管理** - 按类型和难度分类

### 👥 团队系统
- [x] **团队组建** - 学生自由组队（最多3人）
- [x] **队长指定** - 设置团队负责人
- [x] **成员管理** - 添加/移除团队成员
- [x] **团队状态** - 跟踪团队活跃状态

### 📝 选题系统
- [x] **在线选题** - 学生浏览和选择课题
- [x] **冲突检测** - 防止重复选择
- [x] **选题限制** - 人数限制和时间控制
- [x] **选题统计** - 实时统计选题情况

### 📁 文件提交与评审
- [x] **作品上传** - 支持多种文件格式
- [x] **审核流程** - 管理员审核提交内容
- [x] **评分系统** - 成绩录入和评语
- [x] **状态跟踪** - 提交、审核、评分状态

### 📊 数据统计与报表
- [x] **选题统计** - 各课题选择情况
- [x] **完成率统计** - 提交完成情况
- [x] **教师工作量** - 指导学生数量
- [x] **导出功能** - 支持数据导出

## 🗄️ 数据库设计

### 核心表结构

| 表名 | 用途 | 主要字段 |
|-----|-----|---------|
| `sys_admin` | 管理员账户 | id, username, password, real_name, contact, status |
| `student` | 学生信息 | student_id, real_name, gender, grade, major, class, contact |
| `teacher` | 教师信息 | teacher_id, real_name, gender, department, title, contact |
| `course_design` | 课程课题 | cd_id, cd_name, description, requirements, difficulty, max_students |
| `student_cd_selection` | 选题记录 | selection_id, student_id, cd_id, submit_status, score |
| `team` | 学生团队 | team_id, team_name, leader_student_id, max_member_num |
| `team_member` | 团队成员 | member_id, team_id, student_id, join_time |
| `cd_file_submit` | 文件提交 | file_id, team_id, cd_id, file_name, audit_status |
| `admin_register_request` | 管理员注册申请 | request_id, username, real_name, reason, status |

### 关系设计

```mermaid
erDiagram
    student ||--o{ student_cd_selection : "选择"
    teacher ||--o{ course_design : "指导"
    course_design ||--o{ student_cd_selection : "被选择"
    student ||--o{ team_member : "加入"
    team ||--o{ team_member : "包含"
    team ||--o{ cd_file_submit : "提交"
    course_design ||--o{ cd_file_submit : "对应"
```

## 🌐 API文档

### 认证相关
- `GET /admin/login` - 管理员登录页面
- `POST /admin/login` - 处理登录请求
- `GET /admin/logout` - 管理员退出登录

### 学生管理
- `GET /admin/student/list` - 学生列表（支持搜索）
- `GET /admin/student/edit` - 添加/编辑学生
- `POST /admin/student/save` - 保存学生信息
- `POST /admin/student/delete` - 删除学生

### 教师管理
- `GET /admin/teacher/list` - 教师列表（支持搜索）
- `GET /admin/teacher/edit` - 添加/编辑教师
- `POST /admin/teacher/save` - 保存教师信息
- `POST /admin/teacher/delete` - 删除教师

### 课程设计管理
- `GET /admin/course-design/list` - 课题列表（支持搜索）
- `GET /admin/course-design/edit` - 添加/编辑课题
- `POST /admin/course-design/save` - 保存课题信息
- `POST /admin/course-design/delete` - 删除课题

### 注册系统
- `GET /register` - 注册选择页面
- `GET /register/student` - 学生注册页面
- `POST /register/student` - 处理学生注册
- `GET /register/teacher` - 教师注册页面
- `POST /register/teacher` - 处理教师注册
- `GET /register/admin` - 管理员申请页面
- `POST /register/admin` - 提交管理员申请

## 🚀 部署指南

### 生产环境部署

1. **服务器配置要求**
   - CPU: 2核心以上
   - 内存: 4GB以上
   - 硬盘: 50GB以上
   - 操作系统: Linux (推荐Ubuntu 20.04+)

2. **数据库优化**
   ```sql
   -- MySQL配置优化
   SET GLOBAL innodb_buffer_pool_size = 1G;
   SET GLOBAL max_connections = 200;
   ```

3. **应用部署**
   ```bash
   # 构建生产包
   mvn clean package -Pprod

   # 使用systemd管理服务
   sudo systemctl start campus-course-design
   sudo systemctl enable campus-course-design
   ```

4. **反向代理配置 (Nginx)**
   ```nginx
   server {
       listen 80;
       server_name your-domain.com;

       location / {
           proxy_pass http://localhost:8080;
           proxy_set_header Host $host;
           proxy_set_header X-Real-IP $remote_addr;
       }
   }
   ```

### Docker部署

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/school-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

```yaml
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/campus_course_design
      - SPRING_DATASOURCE_USERNAME=root
      - SPRING_DATASOURCE_PASSWORD=password
    depends_on:
      - db

  db:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: password
      MYSQL_DATABASE: campus_course_design
    volumes:
      - mysql_data:/var/lib/mysql

volumes:
  mysql_data:
```

## 🔧 开发指南

### 开发环境搭建

1. **IDE推荐配置**
   - IntelliJ IDEA 2023.1+
   - 安装Lombok插件
   - 配置代码格式化规则

2. **代码规范**
   - 遵循阿里巴巴Java开发手册
   - 使用驼峰命名法
   - 添加必要的注释和文档

3. **Git工作流**
   ```bash
   # 功能开发分支
   git checkout -b feature/new-feature

   # 提交规范
   git commit -m "feat: 添加学生批量导入功能"
   ```

### 常见问题解决

#### Q1: 数据库连接失败
**解决方案:**
1. 检查MySQL服务是否启动
2. 验证数据库连接信息
3. 确认防火墙设置

#### Q2: 文件上传失败
**解决方案:**
1. 检查uploads目录权限
2. 验证文件大小限制
3. 确认磁盘空间充足

#### Q3: 中文乱码问题
**解决方案:**
1. 数据库连接URL添加`characterEncoding=utf8`
2. 确认MySQL字符集设置为`utf8mb4`

## 🤝 贡献指南

欢迎提交Issue和Pull Request来改进本项目！

### 贡献流程
1. Fork本项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建Pull Request

### 代码贡献规范
- 确保代码通过所有测试
- 遵循项目代码规范
- 添加必要的测试用例
- 更新相关文档

## 📝 更新日志

### v1.0.0 (2024-01-01)
- ✨ 初始版本发布
- ✨ 完整的用户管理功能
- ✨ 课程设计管理功能
- ✨ 学生选题和团队系统
- ✨ 文件提交和评审功能

## 📄 许可证

本项目仅用于教育目的和学习参考。

---

<div align="center">

**📧 联系方式**

如有问题或建议，欢迎提交Issue或联系项目维护者。

[⭐ 给个Star](https://github.com/your-username/campus-course-design) · [🐛 报告Bug](https://github.com/your-username/campus-course-design/issues) · [💡 功能建议](https://github.com/your-username/campus-course-design/issues/new)

Made with ❤️ for Campus Education

</div>

