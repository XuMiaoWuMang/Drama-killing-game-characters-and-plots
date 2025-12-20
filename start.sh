#!/bin/bash

echo "开始构建剧本杀管理系统..."

# 停止并删除现有容器
docker compose down

# 构建并启动服务
docker compose up -d --build

echo "等待服务启动..."
sleep 10

# 显示服务状态
echo "服务状态："
docker compose ps

echo ""
echo "API文档地址: http://localhost:8123/api/doc.html"
echo "数据库连接: localhost:3306"
echo ""
echo "查看日志命令：docker compose logs -f app"
echo "停止服务命令：docker compose down"