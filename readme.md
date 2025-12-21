# 剧本杀管理系统（后端）

基于 Spring Boot + MyBatis-Plus 的剧本杀管理系统后端服务，提供玩家、剧本、角色、线索、游戏会话等基础接口，并集成 Knife4j 在线接口文档。

## 技术栈

- Java 8
- Spring Boot 2.6.13
- MyBatis-Plus 3.5.9
- MySQL 8.0
- Knife4j（Swagger2/OpenAPI2）

## 目录结构（关键）

- `src/main/java/com/example/demo`：后端源码
- `src/main/resources/application.yml`：服务配置
- `murder.sql`：数据库表结构与初始化数据
- `Dockerfile`：后端镜像构建
- `docker-compose.yml`：MySQL + 后端一键启动

## 运行方式一：自动化脚本start.sh（推荐）

在项目根目录执行：

```bash
bash start.sh
```

访问：
- 服务地址：`http://localhost:8123/api`
- Knife4j 文档：`http://localhost:8123/api/doc.html`

停止:
```bash
docker compose down
```

## 运行方式二：Docker Compose

在项目根目录执行：

```bash
docker compose up -d --build
```

访问：
- 服务地址：`http://localhost:8123/api`
- Knife4j 文档：`http://localhost:8123/api/doc.html`

停止：
```bash
docker compose down
```

如果需要重置数据库（会清空 MySQL 数据卷）：
```bash
docker compose down -v
```

### Docker Compose 默认配置

- MySQL：`localhost:3306`
- 数据库：`murder_mystery`
- 用户：`root`
- 密码：`123456`
- Root 密码：`123456`

> `murder.sql` 会在 MySQL 容器首次初始化时自动导入。

## 运行方式三：本地运行（不使用 Docker）

### 1）准备数据库

创建数据库并导入初始化 SQL：

```bash
mysql -uroot -p < murder.sql
```

### 2）修改配置

编辑 `src/main/resources/application.yml`，将数据库连接改为你本机可用的配置（默认是 `localhost:3306`）。

### 3）启动项目

```bash
mvn clean package -DskipTests
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## 配置说明

### 端口与上下文路径

- 端口：`8123`
- context-path：`/api`

对应配置见：`src/main/resources/application.yml`。

### 数据库连接（Docker 环境）

容器内应用会通过环境变量覆盖数据源：

- `SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/murder_mystery?...`
- `SPRING_DATASOURCE_USERNAME=murder_user`
- `SPRING_DATASOURCE_PASSWORD=murder_pass`

## 常见问题

### 1）启动报错：`no main manifest attribute, in app.jar`

原因通常是 `spring-boot-maven-plugin` 的 `repackage` 没有生效（例如配置了 `<skip>true</skip>`）。

解决：确认 `pom.xml` 中 Spring Boot Maven 插件未跳过打包，并重新构建：

```bash
docker compose build --no-cache
```

### 2）MySQL 初始化 SQL 没生效

MySQL 官方镜像仅在“数据目录为空”时执行 `docker-entrypoint-initdb.d` 下的脚本。

解决：清理数据卷后重启：

```bash
docker compose down -v
docker compose up -d --build
```

## 接口文档

启动后打开：

- `http://localhost:8123/api/doc.html`
