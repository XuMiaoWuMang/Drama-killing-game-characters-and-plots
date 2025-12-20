# 构建阶段：使用 Maven + JDK8（已验证存在的镜像）
FROM maven:3.9.6-eclipse-temurin-8 AS build

WORKDIR /app

# 先拷贝 pom.xml 以便缓存依赖
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# 再拷贝源码并构建
COPY src ./src
RUN mvn -B -q -DskipTests package


# 运行阶段：使用 JRE8（已验证存在的镜像）
FROM eclipse-temurin:8-jre

WORKDIR /app

COPY --from=build /app/target/demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8123

CMD ["java", "-jar", "app.jar"]
