#!/usr/bin/env python3
"""提示词管理器测试"""

import unittest
import os
import json
from core.prompt_manager import PromptManager


class TestPromptManager(unittest.TestCase):
    """提示词管理器测试类"""
    
    def setUp(self):
        """设置测试环境"""
        self.prompt_manager = PromptManager()
        # 保存原始提示词文件路径
        self.prompts_file = self.prompt_manager.prompts_file
        # 创建临时测试文件
        self.test_file = os.path.join(os.path.dirname(__file__), "test_prompts.json")
        self.prompt_manager.prompts_file = self.test_file
        # 初始化测试数据
        self.test_prompts = {
            "default": "默认提示词",
            "test": "测试提示词"
        }
        with open(self.test_file, "w", encoding="utf-8") as f:
            json.dump(self.test_prompts, f)
        # 重新加载提示词
        self.prompt_manager.prompts = self.prompt_manager._load_prompts()
    
    def tearDown(self):
        """清理测试环境"""
        if os.path.exists(self.test_file):
            os.remove(self.test_file)
        # 恢复原始文件路径
        self.prompt_manager.prompts_file = self.prompts_file
    
    def test_get_prompt(self):
        """测试获取提示词"""
        # 测试获取默认提示词
        default_prompt = self.prompt_manager.get_prompt()
        self.assertEqual(default_prompt, "默认提示词")
        # 测试获取指定提示词
        test_prompt = self.prompt_manager.get_prompt("test")
        self.assertEqual(test_prompt, "测试提示词")
        # 测试获取不存在的提示词（应该返回默认提示词）
        non_existent_prompt = self.prompt_manager.get_prompt("non_existent")
        self.assertEqual(non_existent_prompt, "默认提示词")
    
    def test_set_prompt(self):
        """测试设置提示词"""
        # 设置新提示词
        self.prompt_manager.set_prompt("new", "新提示词")
        # 验证提示词已设置
        new_prompt = self.prompt_manager.get_prompt("new")
        self.assertEqual(new_prompt, "新提示词")
    
    def test_delete_prompt(self):
        """测试删除提示词"""
        # 删除测试提示词
        result = self.prompt_manager.delete_prompt("test")
        self.assertTrue(result)
        # 验证提示词已删除
        deleted_prompt = self.prompt_manager.get_prompt("test")
        self.assertEqual(deleted_prompt, "默认提示词")
        # 尝试删除默认提示词（应该失败）
        result = self.prompt_manager.delete_prompt("default")
        self.assertFalse(result)
    
    def test_list_prompts(self):
        """测试列出所有提示词"""
        prompts = self.prompt_manager.list_prompts()
        self.assertEqual(prompts, self.test_prompts)
    
    def test_set_current_prompt(self):
        """测试设置当前提示词"""
        # 设置当前提示词
        self.prompt_manager.set_current_prompt("自定义提示词")
        # 验证当前提示词已设置
        current_prompt = self.prompt_manager.get_current_prompt()
        self.assertEqual(current_prompt, "自定义提示词")
    
    def test_use_prompt_template(self):
        """测试使用提示词模板"""
        # 使用测试提示词模板
        result = self.prompt_manager.use_prompt_template("test")
        self.assertTrue(result)
        # 验证当前提示词已更新
        current_prompt = self.prompt_manager.get_current_prompt()
        self.assertEqual(current_prompt, "测试提示词")
        # 尝试使用不存在的模板（应该失败）
        result = self.prompt_manager.use_prompt_template("non_existent")
        self.assertFalse(result)


if __name__ == '__main__':
    unittest.main()
