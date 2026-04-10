#!/usr/bin/env python3
"""日志记录模块"""

import logging
import os
from config.config import config_manager


class Logger:
    """日志记录器"""
    
    def __init__(self):
        """初始化日志记录器"""
        log_file = config_manager.get("logging.file", "chatbot.log")
        log_level = config_manager.get("logging.level", "INFO")
        
        # 确保日志目录存在
        log_dir = os.path.join(os.path.dirname(__file__), "..", "logs")
        os.makedirs(log_dir, exist_ok=True)
        
        log_file_path = os.path.join(log_dir, log_file)
        
        # 配置日志
        self.logger = logging.getLogger("chatbot")
        self.logger.setLevel(getattr(logging, log_level.upper()))
        
        # 清除已有的处理器
        for handler in self.logger.handlers[:]:
            self.logger.removeHandler(handler)
        
        # 文件处理器
        file_handler = logging.FileHandler(log_file_path, encoding="utf-8")
        file_handler.setLevel(getattr(logging, log_level.upper()))
        
        # 控制台处理器
        console_handler = logging.StreamHandler()
        console_handler.setLevel(logging.INFO)
        
        # 格式化器
        formatter = logging.Formatter(
            '%(asctime)s - %(name)s - %(levelname)s - %(message)s'
        )
        file_handler.setFormatter(formatter)
        console_handler.setFormatter(formatter)
        
        # 添加处理器
        self.logger.addHandler(file_handler)
        self.logger.addHandler(console_handler)
    
    def info(self, message: str) -> None:
        """记录信息日志
        
        Args:
            message: 日志消息
        """
        self.logger.info(message)
    
    def warning(self, message: str) -> None:
        """记录警告日志
        
        Args:
            message: 日志消息
        """
        self.logger.warning(message)
    
    def error(self, message: str) -> None:
        """记录错误日志
        
        Args:
            message: 日志消息
        """
        self.logger.error(message)
    
    def debug(self, message: str) -> None:
        """记录调试日志
        
        Args:
            message: 日志消息
        """
        self.logger.debug(message)


# 全局日志记录器实例
logger = Logger()
