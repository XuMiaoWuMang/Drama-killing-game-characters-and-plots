# 前端构建阶段：使用 Node.js
FROM node:lts-alpine AS frontend-build

WORKDIR /frontend

# 复制前端依赖文件
COPY frontend/package*.json .

# 安装依赖
RUN npm install

# 复制前端项目文件
COPY frontend/ .

# 构建前端项目
RUN npm run build

# 后端构建阶段：使用 Maven + JDK8（已验证存在的镜像）
FROM maven:3.9.6-eclipse-temurin-8 AS backend-build

WORKDIR /app

# 先拷贝 pom.xml 以便缓存依赖
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# 再拷贝源码并构建
COPY src ./src
RUN mvn -B -q -DskipTests package

# 后端运行阶段：使用 JRE8（已验证存在的镜像）
FROM eclipse-temurin:8-jre AS backend

WORKDIR /app

COPY --from=backend-build /app/target/demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8123

CMD ["java", "-jar", "app.jar"]

# 前端运行阶段：使用 Nginx
FROM nginx:alpine AS frontend

# 复制前端构建结果到Nginx目录
COPY --from=frontend-build /frontend/dist /usr/share/nginx/html

# 复制Nginx配置文件
COPY frontend/nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
