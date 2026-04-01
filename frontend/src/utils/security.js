// 安全相关工具函数

/**
 * 输入验证 - 验证手机号
 * @param {string} phone - 手机号
 * @returns {boolean} 是否有效
 */
export const validatePhone = (phone) => {
  const phoneRegex = /^1[3-9]\d{9}$/
  return phoneRegex.test(phone)
}

/**
 * 输入验证 - 验证邮箱
 * @param {string} email - 邮箱
 * @returns {boolean} 是否有效
 */
export const validateEmail = (email) => {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return emailRegex.test(email)
}

/**
 * 输入验证 - 验证密码强度
 * @param {string} password - 密码
 * @returns {object} 密码强度信息
 */
export const validatePassword = (password) => {
  let strength = 0
  let message = ''
  
  if (password.length >= 8) strength += 1
  if (/[A-Z]/.test(password)) strength += 1
  if (/[a-z]/.test(password)) strength += 1
  if (/\d/.test(password)) strength += 1
  if (/[!@#$%^&*(),.?":{}|<>]/.test(password)) strength += 1
  
  switch (strength) {
    case 0:
    case 1:
      message = '密码强度：弱'
      break
    case 2:
    case 3:
      message = '密码强度：中'
      break
    case 4:
    case 5:
      message = '密码强度：强'
      break
  }
  
  return {
    strength,
    message,
    isValid: strength >= 3
  }
}

/**
 * XSS防御 - 转义HTML特殊字符
 * @param {string} str - 原始字符串
 * @returns {string} 转义后的字符串
 */
export const escapeHtml = (str) => {
  const map = {
    '&': '&amp;',
    '<': '&lt;',
    '>': '&gt;',
    '"': '&quot;',
    "'": '&#039;'
  }
  return str.replace(/[&<>"']/g, (m) => map[m])
}

/**
 * CSRF防护 - 生成CSRF token
 * @returns {string} CSRF token
 */
export const generateCsrfToken = () => {
  return Math.random().toString(36).substring(2, 15) + Math.random().toString(36).substring(2, 15)
}

/**
 * 敏感数据加密 - 简单的字符串加密（实际项目中应使用更安全的加密方式）
 * @param {string} data - 原始数据
 * @param {string} key - 密钥
 * @returns {string} 加密后的数据
 */
export const encryptData = (data, key) => {
  let result = ''
  for (let i = 0; i < data.length; i++) {
    const charCode = data.charCodeAt(i) ^ key.charCodeAt(i % key.length)
    result += String.fromCharCode(charCode)
  }
  return btoa(result)
}

/**
 * 敏感数据解密 - 对应上面的加密方法
 * @param {string} encryptedData - 加密数据
 * @param {string} key - 密钥
 * @returns {string} 解密后的数据
 */
export const decryptData = (encryptedData, key) => {
  const decoded = atob(encryptedData)
  let result = ''
  for (let i = 0; i < decoded.length; i++) {
    const charCode = decoded.charCodeAt(i) ^ key.charCodeAt(i % key.length)
    result += String.fromCharCode(charCode)
  }
  return result
}

/**
 * 安全存储 - 将数据安全存储到localStorage
 * @param {string} key - 存储键名
 * @param {any} value - 存储值
 */
export const safeLocalStorageSet = (key, value) => {
  try {
    const serializedValue = JSON.stringify(value)
    localStorage.setItem(key, serializedValue)
  } catch (error) {
    console.error('Error storing data in localStorage:', error)
  }
}

/**
 * 安全存储 - 从localStorage安全获取数据
 * @param {string} key - 存储键名
 * @param {any} defaultValue - 默认值
 * @returns {any} 存储的值或默认值
 */
export const safeLocalStorageGet = (key, defaultValue = null) => {
  try {
    const serializedValue = localStorage.getItem(key)
    if (serializedValue === null) {
      return defaultValue
    }
    return JSON.parse(serializedValue)
  } catch (error) {
    console.error('Error getting data from localStorage:', error)
    return defaultValue
  }
}

/**
 * 安全存储 - 从localStorage安全删除数据
 * @param {string} key - 存储键名
 */
export const safeLocalStorageRemove = (key) => {
  try {
    localStorage.removeItem(key)
  } catch (error) {
    console.error('Error removing data from localStorage:', error)
  }
}

/**
 * 验证token是否过期
 * @param {string} token - JWT token
 * @returns {boolean} 是否已过期
 */
export const isTokenExpired = (token) => {
  try {
    const payload = JSON.parse(atob(token.split('.')[1]))
    const now = Math.floor(Date.now() / 1000)
    return payload.exp < now
  } catch (error) {
    return true
  }
}

/**
 * 生成安全的随机字符串
 * @param {number} length - 字符串长度
 * @returns {string} 随机字符串
 */
export const generateRandomString = (length = 32) => {
  const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'
  let result = ''
  for (let i = 0; i < length; i++) {
    result += chars.charAt(Math.floor(Math.random() * chars.length))
  }
  return result
}