#!/usr/bin/env python3
"""配置管理器测试"""

import unittest
import os
import json
from config.config import ConfigManager


class TestConfigManager(unittest.TestCase):
    """配置管理器测试类"""
    
    def setUp(self):
        """设置测试环境"""
        # 创建临时测试配置文件
        self.test_file = os.path.join(os.path.dirname(__file__), "test_config.json")
        self.config_manager = ConfigManager(self.test_file)
        # 初始化测试配置
        self.test_config = {
            "api": {
                "url": "https://test-api.com",
                "key": "test-key",
                "model": "test-model"
            },
            "prompt": {
                "default": "测试提示词"
            }
        }
        with open(self.test_file, "w", encoding="utf-8") as f:
            json.dump(self.test_config, f)
        # 重新加载配置
        self.config_manager.config = self.config_manager._load_config()
    
    def tearDown(self):
        """清理测试环境"""
        if os.path.exists(self.test_file):
            os.remove(self.test_file)
    
    def test_get(self):
        """测试获取配置值"""
        # 测试获取嵌套配置
        url = self.config_manager.get("api.url")
        self.assertEqual(url, "https://test-api.com")
        # 测试获取不存在的配置（应该返回默认值）
        non_existent = self.config_manager.get("non_existent", "default_value")
        self.assertEqual(non_existent, "default_value")
    
    def test_set(self):
        """测试设置配置值"""
        # 设置新配置
        self.config_manager.set("api.key", "new-key")
        # 验证配置已设置
        new_key = self.config_manager.get("api.key")
        self.assertEqual(new_key, "new-key")
    
    def test_update_api_config(self):
        """测试更新API配置"""
        # 更新API配置
        self.config_manager.update_api_config(
            url="https://new-api.com",
            key="new-api-key"
        )
        # 验证配置已更新
        new_url = self.config_manager.get("api.url")
        new_key = self.config_manager.get("api.key")
        self.assertEqual(new_url, "https://new-api.com")
        self.assertEqual(new_key, "new-api-key")
    
    def test_update_prompt_config(self):
        """测试更新提示词配置"""
        # 更新提示词配置
        self.config_manager.update_prompt_config("新的默认提示词")
        # 验证配置已更新
        new_prompt = self.config_manager.get("prompt.default")
        self.assertEqual(new_prompt, "新的默认提示词")


if __name__ == '__main__':
    unittest.main()
