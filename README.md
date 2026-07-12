# Online Exam 后端项目

这是一个基于 Spring Boot 的在线考试系统后端项目，提供用户管理、题库管理、题目管理等基础能力，适合做课程作业、练习项目或二次开发。

## 项目简介

- 后端框架：Spring Boot 3.3.5
- Java 版本：17
- 持久层：MyBatis-Plus
- 数据库：MySQL
- 构建工具：Maven
- 主要入口：OnlineExamApplication

## 项目结构说明

- src/main/java：后端业务代码
- src/main/resources：配置文件、Mapper XML、静态资源
- src/test/java：测试代码

## 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

## 数据库准备

1. 在 MySQL 中创建数据库：

```sql
create database exam_system;
```

2. 确保应用配置中的数据库账号密码正确。

配置文件位置：
- src/main/resources/application.yaml

默认配置中使用的数据库信息为：
- 数据库名：exam_system
- 用户名：root
- 密码：4963266

如果你的本地 MySQL 账号密码不同，请先修改配置文件。

## 后端启动方式

### 方式一：使用 Maven 启动

在项目根目录下执行：

Windows:

```bash
mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

### 方式二：先打包后运行

```bash
mvn clean package
java -jar target/online-exam-0.0.1-SNAPSHOT.jar
```

## 启动成功后

服务启动后，默认监听端口：

- http://localhost:8081

## 常见说明

- 项目启动依赖数据库，启动前请确认 MySQL 已经开启并且数据库已创建。
- 如遇到端口占用问题，可以修改 application.yaml 中的 server.port 配置。
- 如需继续开发，可从控制器层开始阅读接口实现。
