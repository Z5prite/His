#!/usr/bin/env python3
"""Web服务器模块"""

from flask import Flask, render_template, request, jsonify
from core.api_handler import api_handler
from core.prompt_manager import prompt_manager
from core.chat_history import chat_history_manager
from core.logger import logger
from config.config import config_manager

app = Flask(__name__, template_folder='templates', static_folder='static')


@app.route('/')
def index():
    """首页"""
    return render_template('index.html')


@app.route('/api/chat', methods=['POST'])
def chat():
    """处理聊天请求"""
    data = request.json
    user_message = data.get('message', '')
    
    if not user_message.strip():
        return jsonify({'error': '消息不能为空'}), 400
    
    # 记录用户消息
    chat_history_manager.add_message('user', user_message, prompt_manager.get_current_prompt())
    logger.info(f"用户问题: {user_message}")
    
    # 获取AI回答
    response = api_handler.send_request(
        prompt_manager.get_current_prompt(),
        user_message
    )
    
    # 记录AI回答
    chat_history_manager.add_message('assistant', response, prompt_manager.get_current_prompt())
    logger.info(f"系统回答: {response}")
    
    return jsonify({'response': response})


@app.route('/api/history', methods=['GET'])
def get_history():
    """获取历史记录"""
    limit = request.args.get('limit', type=int)
    history = chat_history_manager.get_history(limit)
    return jsonify({'history': history})


@app.route('/api/history/clear', methods=['POST'])
def clear_history():
    """清空历史记录"""
    chat_history_manager.clear_history()
    logger.info("清空历史记录")
    return jsonify({'message': '历史记录已清空'})


@app.route('/api/config', methods=['GET', 'POST'])
def config():
    """获取或更新配置"""
    if request.method == 'GET':
        return jsonify({
            'api_url': config_manager.get('api.url'),
            'api_model': config_manager.get('api.model'),
            'api_key_configured': bool(config_manager.get('api.key')),
            'current_prompt': prompt_manager.get_current_prompt()
        })
    
    elif request.method == 'POST':
        data = request.json
        url = data.get('api_url')
        key = data.get('api_key')
        model = data.get('api_model')
        prompt = data.get('prompt')
        
        # 更新API配置
        if url or key or model:
            config_manager.update_api_config(url, key, model)
            api_handler.update_config(url, key, model)
        
        # 更新提示词
        if prompt:
            prompt_manager.set_current_prompt(prompt)
        
        logger.info("更新配置")
        return jsonify({'message': '配置已更新'})


@app.route('/api/prompts', methods=['GET'])
def get_prompts():
    """获取所有提示词模板"""
    prompts = prompt_manager.list_prompts()
    return jsonify({'prompts': prompts})


@app.route('/api/prompts/use', methods=['POST'])
def use_prompt():
    """使用提示词模板"""
    data = request.json
    template_name = data.get('template')
    
    if prompt_manager.use_prompt_template(template_name):
        logger.info(f"使用提示词模板: {template_name}")
        return jsonify({'message': f'已切换到提示词模板: {template_name}'})
    else:
        return jsonify({'error': '提示词模板不存在'}), 404


def run_web_server(host='0.0.0.0', port=5000, debug=False):
    """运行Web服务器"""
    print(f"启动Web服务器: http://{host}:{port}")
    app.run(host=host, port=port, debug=debug)


if __name__ == '__main__':
    run_web_server(debug=True)
