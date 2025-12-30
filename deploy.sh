#!/bin/bash

# 自动化部署脚本 for Drama-killing-game-characters-and-plots
# 功能：构建、启动、停止、重启、清理Docker容器和镜像

# 定义颜色变量
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# 检查Docker是否安装
check_docker() {
    if ! command -v docker &> /dev/null; then
        echo -e "${RED}错误：Docker 未安装！${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ Docker 已安装${NC}"
}

# 检查Docker Compose是否安装
check_docker_compose() {
    if ! docker compose version &> /dev/null; then
        echo -e "${RED}错误：Docker Compose 未安装！${NC}"
        exit 1
    fi
    echo -e "${GREEN}✓ Docker Compose 已安装${NC}"
}

# 构建所有服务
build_services() {
    echo -e "${BLUE}开始构建Docker镜像...${NC}"
    sudo docker compose build
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ 镜像构建成功${NC}"
    else
        echo -e "${RED}错误：镜像构建失败${NC}"
        exit 1
    fi
}

# 启动所有服务
start_services() {
    echo -e "${BLUE}开始启动服务...${NC}"
    sudo docker compose up -d
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ 服务启动成功${NC}"
        echo -e "${BLUE}服务访问地址：${NC}"
        echo -e "${GREEN}  前端应用：http://localhost${NC}"
        echo -e "${GREEN}  后端API：http://localhost:8123/api${NC}"
        echo -e "${GREEN}  API文档：http://localhost:8123/api/doc.html${NC}"
    else
        echo -e "${RED}错误：服务启动失败${NC}"
        exit 1
    fi
}

# 停止所有服务
stop_services() {
    echo -e "${BLUE}开始停止服务...${NC}"
    sudo docker compose down
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ 服务停止成功${NC}"
    else
        echo -e "${RED}错误：服务停止失败${NC}"
        exit 1
    fi
}

# 重启所有服务
restart_services() {
    stop_services
    start_services
}

# 显示服务状态
show_status() {
    echo -e "${BLUE}显示服务状态...${NC}"
    sudo docker compose ps
}

# 查看日志
show_logs() {
    echo -e "${BLUE}查看服务日志...${NC}"
    sudo docker compose logs -f --tail=100
}

# 清理所有容器和镜像
cleanup() {
    echo -e "${YELLOW}警告：此操作将删除所有容器、网络和未使用的镜像${NC}"
    read -p "确定要继续吗？(y/N): " confirm
    if [[ $confirm =~ ^[Yy]$ ]]; then
        sudo docker compose down -v
        sudo docker system prune -af
        echo -e "${GREEN}✓ 清理完成${NC}"
    else
        echo -e "${YELLOW}取消清理操作${NC}"
    fi
}

# 显示帮助信息
show_help() {
    echo -e "${BLUE}Drama-killing-game-characters-and-plots 自动化部署脚本${NC}"
    echo ""
    echo "使用方法：$0 [选项]"
    echo ""
    echo "选项："
    echo "  build          构建所有Docker镜像"
    echo "  up             启动所有服务"
    echo "  down           停止所有服务"
    echo "  restart        重启所有服务"
    echo "  status         显示服务状态"
    echo "  logs           查看服务日志"
    echo "  deploy         构建并启动所有服务（完整部署）"
    echo "  cleanup        清理所有容器、网络和未使用的镜像"
    echo "  help           显示此帮助信息"
    echo ""
}

# 主函数
main() {
    # 检查Docker和Docker Compose
    check_docker
    check_docker_compose
    
    # 根据参数执行操作
    case "$1" in
        build)
            build_services
            ;;
        up)
            start_services
            ;;
        down)
            stop_services
            ;;
        restart)
            restart_services
            ;;
        status)
            show_status
            ;;
        logs)
            show_logs
            ;;
        deploy)
            build_services
            start_services
            show_status
            ;;
        cleanup)
            cleanup
            ;;
        help|--help|-h)
            show_help
            ;;
        *)
            echo -e "${RED}错误：未知选项 '$1'${NC}"
            show_help
            exit 1
            ;;
    esac
}

# 执行主函数
main "$@"
