#!/usr/bin/env python3
"""API请求处理模块"""

import requests
import json
from typing import Dict, Any, Optional
from config.config import config_manager


class APIHandler:
    """API请求处理器"""
    
    def __init__(self):
        """初始化API处理器"""
        self.api_url = config_manager.get("api.url")
        self.api_key = config_manager.get("api.key")
        self.model = config_manager.get("api.model")
    
    def update_config(self, url: str = None, key: str = None, model: str = None) -> None:
        """更新API配置
        
        Args:
            url: API URL
            key: API密钥
            model: 模型名称
        """
        if url:
            self.api_url = url
        if key:
            self.api_key = key
        if model:
            self.model = model
    
    def send_request(self, prompt: str, user_message: str) -> Optional[str]:
        """发送API请求
        
        Args:
            prompt: 系统提示词
            user_message: 用户消息
            
        Returns:
            API响应内容
        """
        if not self.api_key:
            return "错误：API密钥未配置"
        
        headers = {
            "Content-Type": "application/json",
            "Authorization": f"Bearer {self.api_key}"
        }
        
        data = {
            "model": self.model,
            "messages": [
                {"role": "system", "content": prompt},
                {"role": "user", "content": user_message}
            ],
            "temperature": 0.7
        }
        
        try:
            response = requests.post(
                self.api_url,
                headers=headers,
                data=json.dumps(data, ensure_ascii=False).encode("utf-8"),
                timeout=30
            )
            
            response.raise_for_status()
            result = response.json()
            
            if "choices" in result and len(result["choices"]) > 0:
                return result["choices"][0]["message"]["content"]
            else:
                return "错误：API响应格式不正确"
                
        except Exception as e:
            return f"错误：API请求失败 - {str(e)}"


# 全局API处理器实例
api_handler = APIHandler()
