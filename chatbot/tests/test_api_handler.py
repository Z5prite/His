#!/usr/bin/env python3
"""API处理器测试"""

import unittest
from unittest.mock import Mock, patch
from core.api_handler import APIHandler


class TestAPIHandler(unittest.TestCase):
    """API处理器测试类"""
    
    def setUp(self):
        """设置测试环境"""
        self.api_handler = APIHandler()
    
    def test_send_request_no_api_key(self):
        """测试API密钥未配置的情况"""
        self.api_handler.api_key = ""
        response = self.api_handler.send_request("测试提示词", "测试问题")
        self.assertIn("API密钥未配置", response)
    
    @patch('core.api_handler.requests.post')
    def test_send_request_success(self, mock_post):
        """测试API请求成功的情况"""
        # 模拟成功响应
        mock_response = Mock()
        mock_response.raise_for_status = Mock()
        mock_response.json.return_value = {
            "choices": [
                {
                    "message": {
                        "content": "测试回答"
                    }
                }
            ]
        }
        mock_post.return_value = mock_response
        
        # 设置API密钥
        self.api_handler.api_key = "test_key"
        
        response = self.api_handler.send_request("测试提示词", "测试问题")
        self.assertEqual(response, "测试回答")
    
    @patch('core.api_handler.requests.post')
    def test_send_request_api_error(self, mock_post):
        """测试API请求失败的情况"""
        # 模拟API错误
        mock_post.side_effect = Exception("API错误")
        
        # 设置API密钥
        self.api_handler.api_key = "test_key"
        
        response = self.api_handler.send_request("测试提示词", "测试问题")
        self.assertIn("API请求失败", response)
    
    @patch('core.api_handler.requests.post')
    def test_send_request_invalid_response(self, mock_post):
        """测试API响应格式不正确的情况"""
        # 模拟无效响应
        mock_response = Mock()
        mock_response.raise_for_status = Mock()
        mock_response.json.return_value = {}
        mock_post.return_value = mock_response
        
        # 设置API密钥
        self.api_handler.api_key = "test_key"
        
        response = self.api_handler.send_request("测试提示词", "测试问题")
        self.assertIn("API响应格式不正确", response)


if __name__ == '__main__':
    unittest.main()
