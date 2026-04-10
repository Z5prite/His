#!/usr/bin/env python3
"""配置文件管理模块"""

import os
import json
from typing import Dict, Any


class ConfigManager:
    """配置管理器"""
    
    def __init__(self, config_file: str = "config.json"):
        """初始化配置管理器
        
        Args:
            config_file: 配置文件路径
        """
        self.config_file = os.path.join(os.path.dirname(__file__), config_file)
        self.config = self._load_config()
    
    def _load_config(self) -> Dict[str, Any]:
        """加载配置文件
        
        Returns:
            配置字典
        """
        default_config = {
            "api": {
                "url": "https://api.openai.com/v1/chat/completions",
                "key": "",
                "model": "gpt-3.5-turbo"
            },
            "prompt": {
                "default": "你是一个智能客服助手，请问有什么可以帮助您的？"
            },
            "logging": {
                "level": "INFO",
                "file": "chatbot.log"
            }
        }
        
        if os.path.exists(self.config_file):
            try:
                with open(self.config_file, "r", encoding="utf-8") as f:
                    return json.load(f)
            except Exception:
                return default_config
        else:
            # 保存默认配置
            self._save_config(default_config)
            return default_config
    
    def _save_config(self, config: Dict[str, Any]) -> None:
        """保存配置文件
        
        Args:
            config: 配置字典
        """
        with open(self.config_file, "w", encoding="utf-8") as f:
            json.dump(config, f, indent=2, ensure_ascii=False)
    
    def get(self, key: str, default: Any = None) -> Any:
        """获取配置值
        
        Args:
            key: 配置键，支持点号分隔的路径
            default: 默认值
            
        Returns:
            配置值
        """
        keys = key.split(".")
        value = self.config
        
        for k in keys:
            if isinstance(value, dict) and k in value:
                value = value[k]
            else:
                return default
        
        return value
    
    def set(self, key: str, value: Any) -> None:
        """设置配置值
        
        Args:
            key: 配置键，支持点号分隔的路径
            value: 配置值
        """
        keys = key.split(".")
        config = self.config
        
        for k in keys[:-1]:
            if k not in config:
                config[k] = {}
            config = config[k]
        
        config[keys[-1]] = value
        self._save_config(self.config)
    
    def update_api_config(self, url: str = None, key: str = None, model: str = None) -> None:
        """更新API配置
        
        Args:
            url: API URL
            key: API密钥
            model: 模型名称
        """
        if url:
            self.set("api.url", url)
        if key:
            self.set("api.key", key)
        if model:
            self.set("api.model", model)
    
    def update_prompt_config(self, default_prompt: str = None) -> None:
        """更新提示词配置
        
        Args:
            default_prompt: 默认提示词
        """
        if default_prompt:
            self.set("prompt.default", default_prompt)


# 全局配置实例
config_manager = ConfigManager()
