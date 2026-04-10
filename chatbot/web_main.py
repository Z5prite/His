#!/usr/bin/env python3
"""Web版本智能问答客服系统主入口"""

import sys
import os

# 添加项目根目录到Python路径
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from ui.web_server import run_web_server


def main():
    """主函数"""
    print("智能问答客服系统 - Web版本")
    print("=" * 40)
    print("正在启动Web服务器...")
    print("启动后请在浏览器中访问: http://localhost:5000")
    print("=" * 40)
    
    run_web_server(host='0.0.0.0', port=5000, debug=True)


if __name__ == "__main__":
    main()
