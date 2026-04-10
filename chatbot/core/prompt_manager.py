#!/usr/bin/env python3
"""提示词管理模块"""

import os
import json
from typing import Dict, Optional
from config.config import config_manager


class PromptManager:
    """提示词管理器"""
    
    def __init__(self):
        """初始化提示词管理器"""
        self.prompts_file = os.path.join(os.path.dirname(__file__), "..", "config", "prompts.json")
        self.prompts = self._load_prompts()
        self.current_prompt = config_manager.get("prompt.default")
    
    def _load_prompts(self) -> Dict[str, str]:
        """加载提示词配置
        
        Returns:
            提示词字典
        """
        default_prompts = {
            "default": "你是一个智能客服助手，请问有什么可以帮助您的？",
            "technical": "你是一个技术支持助手，专注于解决技术问题。请提供详细的技术解答。",
            "sales": "你是一个销售助手，致力于帮助用户了解产品并促成销售。"
        }
        
        if os.path.exists(self.prompts_file):
            try:
                with open(self.prompts_file, "r", encoding="utf-8") as f:
                    return json.load(f)
            except Exception:
                return default_prompts
        else:
            # 保存默认提示词
            self._save_prompts(default_prompts)
            return default_prompts
    
    def _save_prompts(self, prompts: Dict[str, str]) -> None:
        """保存提示词配置
        
        Args:
            prompts: 提示词字典
        """
        with open(self.prompts_file, "w", encoding="utf-8") as f:
            json.dump(prompts, f, indent=2, ensure_ascii=False)
    
    def get_prompt(self, name: str = "default") -> Optional[str]:
        """获取提示词
        
        Args:
            name: 提示词名称
            
        Returns:
            提示词内容
        """
        return self.prompts.get(name, self.prompts.get("default"))
    
    def set_prompt(self, name: str, content: str) -> None:
        """设置提示词
        
        Args:
            name: 提示词名称
            content: 提示词内容
        """
        self.prompts[name] = content
        self._save_prompts(self.prompts)
    
    def delete_prompt(self, name: str) -> bool:
        """删除提示词
        
        Args:
            name: 提示词名称
            
        Returns:
            是否删除成功
        """
        if name != "default" and name in self.prompts:
            del self.prompts[name]
            self._save_prompts(self.prompts)
            return True
        return False
    
    def list_prompts(self) -> Dict[str, str]:
        """列出所有提示词
        
        Returns:
            提示词字典
        """
        return self.prompts
    
    def set_current_prompt(self, prompt: str) -> None:
        """设置当前提示词
        
        Args:
            prompt: 提示词内容
        """
        self.current_prompt = prompt
    
    def get_current_prompt(self) -> str:
        """获取当前提示词
        
        Returns:
            当前提示词内容
        """
        return self.current_prompt
    
    def use_prompt_template(self, name: str) -> bool:
        """使用提示词模板
        
        Args:
            name: 提示词模板名称
            
        Returns:
            是否成功使用
        """
        if name in self.prompts:
            self.current_prompt = self.prompts[name]
            return True
        return False


# 全局提示词管理器实例
prompt_manager = PromptManager()
