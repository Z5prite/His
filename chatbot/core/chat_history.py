#!/usr/bin/env python3
"""聊天记录管理模块"""

import os
import json
from datetime import datetime
from typing import List, Dict, Any


class ChatHistoryManager:
    """聊天记录管理器"""
    
    def __init__(self):
        """初始化聊天记录管理器"""
        self.history_file = os.path.join(os.path.dirname(__file__), "..", "config", "chat_history.json")
        self.history = self._load_history()
    
    def _load_history(self) -> List[Dict[str, Any]]:
        """加载聊天记录
        
        Returns:
            聊天记录列表
        """
        if os.path.exists(self.history_file):
            try:
                with open(self.history_file, "r", encoding="utf-8") as f:
                    return json.load(f)
            except Exception:
                return []
        return []
    
    def _save_history(self) -> None:
        """保存聊天记录"""
        with open(self.history_file, "w", encoding="utf-8") as f:
            json.dump(self.history, f, indent=2, ensure_ascii=False)
    
    def add_message(self, role: str, content: str, prompt: str = "") -> None:
        """添加消息到历史记录
        
        Args:
            role: 消息角色 (user/assistant)
            content: 消息内容
            prompt: 使用的提示词
        """
        message = {
            "timestamp": datetime.now().isoformat(),
            "role": role,
            "content": content,
            "prompt": prompt
        }
        self.history.append(message)
        self._save_history()
    
    def get_history(self, limit: int = None) -> List[Dict[str, Any]]:
        """获取历史记录
        
        Args:
            limit: 限制返回的记录数量，None表示返回所有
            
        Returns:
            聊天记录列表
        """
        if limit:
            return self.history[-limit:]
        return self.history
    
    def clear_history(self) -> None:
        """清空历史记录"""
        self.history = []
        self._save_history()
    
    def search_history(self, keyword: str) -> List[Dict[str, Any]]:
        """搜索历史记录
        
        Args:
            keyword: 搜索关键词
            
        Returns:
            匹配的聊天记录列表
        """
        results = []
        for message in self.history:
            if keyword in message.get("content", ""):
                results.append(message)
        return results


# 全局聊天记录管理器实例
chat_history_manager = ChatHistoryManager()
