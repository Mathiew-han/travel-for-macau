#!/bin/bash

# 微信小程序图标生成脚本
# 使用 ImageMagick 生成简单的图标

echo "======================================"
echo "微信小程序图标生成脚本"
echo "======================================"

# 检查 ImageMagick 是否安装
if ! command -v convert &> /dev/null; then
    echo "❌ 错误：未安装 ImageMagick"
    echo ""
    echo "请先安装 ImageMagick："
    echo "  macOS: brew install imagemagick"
    echo "  Ubuntu: sudo apt-get install imagemagick"
    echo "  Windows: 下载安装包 https://imagemagick.org/"
    exit 1
fi

echo "✅ 检测到 ImageMagick 已安装"
echo ""

# 创建图标目录
ICON_DIR="assets/icons"
mkdir -p "$ICON_DIR"

echo "📁 创建图标目录: $ICON_DIR"
echo ""

# 图标配置
declare -A ICONS=(
    ["home"]="🏠"
    ["attraction"]="🏛️"
    ["weather"]="☀️"
    ["favorite"]="❤️"
    ["user"]="👤"
)

# 生成图标函数
generate_icon() {
    local name=$1
    local emoji=$2
    local active=$3
    
    # 普通图标 - 灰色
    convert -size 81x81 xc:transparent \
        -font Apple-Color-Emoji,Segoe-UI-Emoji,Noto-Color-Emoji \
        -pointsize 50 \
        -fill "#999999" \
        -gravity center \
        -annotate +0+0 "$emoji" \
        "$ICON_DIR/${name}.png"
    
    # 激活图标 - 蓝色
    convert -size 81x81 xc:transparent \
        -font Apple-Color-Emoji,Segoe-UI-Emoji,Noto-Color-Emoji \
        -pointsize 50 \
        -fill "#1296db" \
        -gravity center \
        -annotate +0+0 "$emoji" \
        "$ICON_DIR/${name}-active.png"
    
    echo "  ✅ 生成: ${name}.png"
    echo "  ✅ 生成: ${name}-active.png"
}

# 生成所有图标
echo "🎨 开始生成图标..."
echo ""

for name in "${!ICONS[@]}"; do
    emoji="${ICONS[$name]}"
    generate_icon "$name" "$emoji"
done

echo ""
echo "======================================"
echo "✅ 图标生成完成！"
echo "======================================"
echo ""
echo "生成的图标位置："
echo "  $ICON_DIR/"
echo ""
echo "图标列表："
ls -lh "$ICON_DIR/"
echo ""
echo "💡 提示："
echo "  - 如果图标显示不正确，请手动替换为 PNG 图片"
echo "  - 图标尺寸要求：81x81 像素（推荐）"
echo "  - 支持格式：PNG、JPG"
echo ""