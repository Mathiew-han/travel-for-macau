#!/usr/bin/env python3
"""
生成微信小程序 TabBar 图标
从 icon_png 目录中选择图标并调整尺寸和颜色
"""

import os
from PIL import Image, ImageOps

# 配置
ICON_PNG_DIR = "assets/icon_png"
OUTPUT_DIR = "assets/icons"
TARGET_SIZE = (81, 81)  # 微信推荐尺寸 81x81

# TabBar 图标映射
TAB_ICONS = {
    "home": {
        "source": "pingtai.png",
        "name": "首页"
    },
    "attraction": {
        "source": "shangyehuaquanqiu.png",
        "name": "景点"
    },
    "weather": {
        "source": "haiguangangkou.png",
        "name": "天气"
    },
    "favorite": {
        "source": "lianmenglian.png",
        "name": "收藏"
    },
    "user": {
        "source": "user.png",
        "name": "我的"
    }
}

def resize_icon(source_path, output_path):
    """调整图标尺寸"""
    try:
        img = Image.open(source_path)
        # 转换为 RGBA 模式
        if img.mode != 'RGBA':
            img = img.convert('RGBA')
        
        # 调整大小，保持比例
        img = img.resize(TARGET_SIZE, Image.LANCZOS)
        img.save(output_path, 'PNG', optimize=True)
        print(f"✓ 生成图标: {output_path}")
        return True
    except Exception as e:
        print(f"✗ 处理失败 {source_path}: {e}")
        return False

def main():
    """主函数"""
    print("开始生成 TabBar 图标...")
    
    # 确保输出目录存在
    os.makedirs(OUTPUT_DIR, exist_ok=True)
    
    # 生成每个 tab 的图标
    for key, icon_info in TAB_ICONS.items():
        source_path = os.path.join(ICON_PNG_DIR, icon_info["source"])
        
        # 检查源文件是否存在
        if not os.path.exists(source_path):
            print(f"✗ 源文件不存在: {source_path}")
            continue
        
        # 生成未选中图标（普通）
        output_normal = os.path.join(OUTPUT_DIR, f"{key}.png")
        resize_icon(source_path, output_normal)
        
        # 生成选中图标（高亮）
        output_active = os.path.join(OUTPUT_DIR, f"{key}-active.png")
        resize_icon(source_path, output_active)
    
    print("\n图标生成完成！")
    print(f"输出目录: {OUTPUT_DIR}")

if __name__ == "__main__":
    main()