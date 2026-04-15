#!/bin/bash

# 澳门旅游推荐系统 - 开发环境启动脚本

echo "=========================================="
echo "澳门旅游推荐系统 - 开发环境启动"
echo "=========================================="
echo ""

# 颜色定义
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# 检查后端是否在运行
check_backend() {
    echo -e "${YELLOW}检查后端服务...${NC}"
    if curl -s http://localhost:8101/api/weather/current > /dev/null 2>&1; then
        echo -e "${GREEN}✓ 后端服务正在运行${NC}"
        return 0
    else
        echo -e "${RED}✗ 后端服务未运行${NC}"
        return 1
    fi
}

# 启动后端服务
start_backend() {
    echo -e "${YELLOW}启动后端服务...${NC}"
    cd ../springboot_init
    
    # 检查 Maven 是否安装
    if ! command -v mvn &> /dev/null; then
        echo -e "${RED}错误: Maven 未安装，请先安装 Maven${NC}"
        return 1
    fi
    
    # 启动 Spring Boot 应用
    mvn spring-boot:run
    
    cd ..
}

# 启动前端服务
start_frontend() {
    echo -e "${YELLOW}启动前端服务...${NC}"
    cd ../html
    
    # 检查 Python3 是否安装
    if command -v python3 &> /dev/null; then
        python3 -m http.server 8080 &
        echo -e "${GREEN}✓ 前端服务已启动在 http://localhost:8080${NC}"
    elif command -v python &> /dev/null; then
        python -m http.server 8080 &
        echo -e "${GREEN}✓ 前端服务已启动在 http://localhost:8080${NC}"
    else
        echo -e "${YELLOW}⚠ Python 未安装，跳过前端服务启动${NC}"
    fi
    
    cd ..
}

# 测试 API 连接
test_api() {
    echo ""
    echo -e "${YELLOW}测试 API 连接...${NC}"
    
    # 测试天气 API
    echo "测试天气 API..."
    curl -s http://localhost:8101/api/weather/current | head -20
    
    # 测试景点 API
    echo ""
    echo "测试景点 API..."
    curl -s http://localhost:8101/api/attractions/popular?limit=3 | head -20
}

# 主流程
main() {
    # 检查后端
    if ! check_backend; then
        echo ""
        read -p "是否启动后端服务? (y/n): " choice
        if [[ $choice == "y" || $choice == "Y" ]]; then
            start_backend
        else
            echo -e "${RED}请手动启动后端服务后再试${NC}"
            exit 1
        fi
    fi
    
    # 启动前端（可选）
    read -p "是否启动前端服务? (y/n): " choice
    if [[ $choice == "y" || $choice == "Y" ]]; then
        start_frontend
    fi
    
    # 测试 API
    read -p "是否测试 API 连接? (y/n): " choice
    if [[ $choice == "y" || $choice == "Y" ]]; then
        test_api
    fi
    
    echo ""
    echo -e "${GREEN}=========================================="
    echo "启动完成！"
    echo "==========================================${NC}"
    echo ""
    echo "服务地址："
    echo "  - 后端 API: http://localhost:8101/api"
    echo "  - API 文档: http://localhost:8101/api/doc.html"
    echo "  - Web 前端: http://localhost:8080"
    echo ""
    echo "微信小程序："
    echo "  1. 打开微信开发者工具"
    echo "  2. 导入项目: $(pwd)"
    echo "  3. 在 config.js 中配置后端地址"
    echo "  4. 点击编译运行"
    echo ""
    echo "注意事项："
    echo "  - 确保后端服务正在运行"
    echo "  - 微信小程序需要在开发者工具中运行"
    echo "  - 首次运行需要准备图标文件（参考 assets/README.md）"
    echo ""
}

# 运行主流程
main