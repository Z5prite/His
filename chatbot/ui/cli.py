#!/usr/bin/env python3
"""命令行界面模块"""

from core.api_handler import api_handler
from core.prompt_manager import prompt_manager
from core.logger import logger
from config.config import config_manager


def display_menu():
    """显示菜单"""
    print("\n=== 智能问答客服系统 ===")
    print("1. 发送问题")
    print("2. 管理提示词")
    print("3. 配置API")
    print("4. 查看当前配置")
    print("5. 退出")
    print("=====================")


def handle_question():
    """处理用户问题"""
    print("\n=== 发送问题 ===")
    print(f"当前提示词: {prompt_manager.get_current_prompt()}")
    
    while True:
        user_input = input("\n请输入您的问题 (输入 '返回' 退出): ")
        
        if user_input == "返回":
            break
        
        if not user_input.strip():
            print("请输入有效的问题")
            continue
        
        # 记录用户问题
        logger.info(f"用户问题: {user_input}")
        
        # 获取回答
        response = api_handler.send_request(
            prompt_manager.get_current_prompt(),
            user_input
        )
        
        # 记录系统回答
        logger.info(f"系统回答: {response}")
        
        # 显示回答
        print("\n=== 系统回答 ===")
        print(response)
        print("=================")


def handle_prompt_management():
    """管理提示词"""
    while True:
        print("\n=== 提示词管理 ===")
        print("1. 查看当前提示词")
        print("2. 查看所有提示词模板")
        print("3. 使用提示词模板")
        print("4. 自定义提示词")
        print("5. 添加提示词模板")
        print("6. 删除提示词模板")
        print("7. 返回主菜单")
        print("==================")
        
        choice = input("请选择操作: ")
        
        if choice == "1":
            print(f"\n当前提示词: {prompt_manager.get_current_prompt()}")
        elif choice == "2":
            prompts = prompt_manager.list_prompts()
            print("\n提示词模板列表:")
            for name, content in prompts.items():
                print(f"\n{name}:")
                print(content)
        elif choice == "3":
            prompts = prompt_manager.list_prompts()
            print("\n可用的提示词模板:")
            for name in prompts:
                print(f"- {name}")
            template_name = input("请输入要使用的模板名称: ")
            if prompt_manager.use_prompt_template(template_name):
                print(f"成功使用提示词模板: {template_name}")
                logger.info(f"使用提示词模板: {template_name}")
            else:
                print("提示词模板不存在")
        elif choice == "4":
            custom_prompt = input("\n请输入自定义提示词: ")
            if custom_prompt.strip():
                prompt_manager.set_current_prompt(custom_prompt)
                print("自定义提示词设置成功")
                logger.info(f"设置自定义提示词")
            else:
                print("提示词不能为空")
        elif choice == "5":
            template_name = input("\n请输入提示词模板名称: ")
            template_content = input("请输入提示词内容: ")
            if template_name.strip() and template_content.strip():
                prompt_manager.set_prompt(template_name, template_content)
                print(f"提示词模板 '{template_name}' 添加成功")
                logger.info(f"添加提示词模板: {template_name}")
            else:
                print("模板名称和内容不能为空")
        elif choice == "6":
            prompts = prompt_manager.list_prompts()
            print("\n可用的提示词模板:")
            for name in prompts:
                if name != "default":
                    print(f"- {name}")
            template_name = input("请输入要删除的模板名称: ")
            if prompt_manager.delete_prompt(template_name):
                print(f"提示词模板 '{template_name}' 删除成功")
                logger.info(f"删除提示词模板: {template_name}")
            else:
                print("无法删除该提示词模板")
        elif choice == "7":
            break
        else:
            print("无效的选择")


def handle_api_config():
    """配置API"""
    print("\n=== API配置 ===")
    print(f"当前API URL: {config_manager.get('api.url')}")
    print(f"当前API模型: {config_manager.get('api.model')}")
    print(f"API密钥已配置: {'是' if config_manager.get('api.key') else '否'}")
    
    url = input("\n请输入新的API URL (留空保持不变): ")
    model = input("请输入新的API模型 (留空保持不变): ")
    key = input("请输入API密钥 (留空保持不变): ")
    
    config_manager.update_api_config(url, key, model)
    api_handler.update_config(url, key, model)
    
    print("API配置更新成功")
    logger.info("更新API配置")


def handle_view_config():
    """查看当前配置"""
    print("\n=== 当前配置 ===")
    print("API配置:")
    print(f"  URL: {config_manager.get('api.url')}")
    print(f"  模型: {config_manager.get('api.model')}")
    print(f"  密钥已配置: {'是' if config_manager.get('api.key') else '否'}")
    print("\n提示词配置:")
    print(f"  默认提示词: {config_manager.get('prompt.default')}")
    print(f"  当前提示词: {prompt_manager.get_current_prompt()}")
    print("\n日志配置:")
    print(f"  级别: {config_manager.get('logging.level')}")
    print(f"  文件: {config_manager.get('logging.file')}")


def run_cli():
    """运行命令行界面"""
    while True:
        display_menu()
        choice = input("请选择操作: ")
        
        if choice == "1":
            handle_question()
        elif choice == "2":
            handle_prompt_management()
        elif choice == "3":
            handle_api_config()
        elif choice == "4":
            handle_view_config()
        elif choice == "5":
            print("再见！")
            break
        else:
            print("无效的选择")
