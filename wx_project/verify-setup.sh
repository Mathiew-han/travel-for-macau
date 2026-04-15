#!/bin/bash

# 微信小程序项目验证脚本
# 用于验证项目结构和依赖是否正确

echo "========================================="
echo "微信小程序项目验证脚本"
echo "========================================="
echo ""

# 颜色定义
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# 检查函数
check_file() {
    if [ -f "$1" ]; then
        echo -e "${GREEN}✓${NC} $1"
        return 0
    else
        echo -e "${RED}✗${NC} $1 (缺失)"
        return 1
    fi
}

check_dir() {
    if [ -d "$1" ]; then
        echo -e "${GREEN}✓${NC} $1/"
        return 0
    else
        echo -e "${RED}✗${NC} $1/ (缺失)"
        return 1
    fi
}

# 检查项目结构
echo "1. 检查项目结构..."
echo "----------------------------------------"
check_file "app.js"
check_file "app.json"
check_file "app.wxss"
check_file "config.js"
check_file "project.config.json"
echo ""

# 检查 API 模块
echo "2. 检查 API 模块..."
echo "----------------------------------------"
check_file "api/user.js"
check_file "api/weather.js"
check_file "api/attraction.js"
check_file "api/favorite.js"
echo ""

# 检查工具模块
echo "3. 检查工具模块..."
echo "----------------------------------------"
check_file "utils/request.js"
check_file "utils/util.js"
echo ""

# 检查页面
echo "4. 检查页面..."
echo "----------------------------------------"
check_dir "pages/index"
check_dir "pages/attractions"
check_dir "pages/attraction-detail"
check_dir "pages/weather"
check_dir "pages/favorites"
check_dir "pages/user"
check_dir "pages/login"
check_dir "pages/register"
check_dir "pages/api-test"
echo ""

# 检查文档
echo "5. 检查文档..."
echo "----------------------------------------"
check_file "README.md"
check_file "API.md"
check_file "STRUCTURE.md"
check_file "QUICKSTART.md"
check_file "TROUBLESHOOTING.md"
check_file "TEST_CHECKLIST.md"
check_file "DEPLOYMENT.md"
check_file "PROJECT_SUMMARY.md"
echo ""

# 检查配置
echo "6. 检查配置..."
echo "----------------------------------------"
check_file "test.config.js"
check_file "test-api.js"
check_file ".eslintrc.js"
echo ""

# 检查 app.json 配置
echo "7. 检查 app.json 配置..."
echo "----------------------------------------"
if grep -q '"pages"' app.json; then
    echo -e "${GREEN}✓${NC} pages 配置存在"
else
    echo -e "${RED}✗${NC} pages 配置缺失"
fi

if grep -q '"tabBar"' app.json; then
    echo -e "${GREEN}✓${NC} tabBar 配置存在"
else
    echo -e "${RED}✗${NC} tabBar 配置缺失"
fi
echo ""

# 检查后端配置
echo "8. 检查后端配置..."
echo "----------------------------------------"
if grep -q "localhost:8101" config.js; then
    echo -e "${GREEN}✓${NC} 后端 URL 配置: http://localhost:8101/api"
else
    echo -e "${YELLOW}⚠${NC} 后端 URL 配置可能需要修改"
fi
echo ""

# 统计
echo "========================================="
echo "验证完成！"
echo "========================================="
echo ""
echo "下一步操作："
echo "1. 准备底部导航栏图标 (参考 assets/README.md)"
echo "2. 启动后端服务: cd springboot_init && mvn spring-boot:run"
echo "3. 使用微信开发者工具打开此项目"
echo "4. 参考 QUICKSTART.md 开始开发"
echo ""
echo "文档列表："
echo "- README.md - 项目说明"
echo "- API.md - API 接口文档"
echo "- QUICKSTART.md - 快速开始"
echo "- TROUBLESHOOTING.md - 故障排除"
echo "- TEST_CHECKLIST.md - 测试清单"
echo ""