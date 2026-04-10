package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.User;
import com.neutech.his.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/user")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/list")
    public Result list(@RequestParam(defaultValue = "1") int page, 
                      @RequestParam(defaultValue = "10") int pageSize, 
                      @RequestParam(required = false) String keyword) {
        logger.info("用户列表查询开始，page: {}, pageSize: {}, keyword: {}", page, pageSize, keyword);
        try {
            List<User> users = userService.getByPage(keyword, page, pageSize);
            int total = userService.getCount(keyword);
            
            Map<String, Object> result = Map.of("list", users, "total", total);
            logger.info("用户列表查询结束，返回用户数: {}, 总用户数: {}", users.size(), total);
            return Result.success(result);
        } catch (Exception e) {
            logger.error("用户列表查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        logger.info("添加用户开始，用户名: {}", user.getUsername());
        try {
            userService.add(user);
            logger.info("添加用户成功");
            return Result.success("添加成功");
        } catch (Exception e) {
            logger.error("添加用户失败", e);
            return Result.error("添加失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        logger.info("更新用户开始，用户ID: {}", user.getId());
        try {
            User existingUser = userService.getById(user.getId());
            if (existingUser != null) {
                userService.update(user);
                logger.info("更新用户成功，用户ID: {}", user.getId());
                return Result.success("更新成功");
            } else {
                logger.warn("更新用户失败，用户不存在，用户ID: {}", user.getId());
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            logger.error("更新用户失败，用户ID: {}", user.getId(), e);
            return Result.error("更新失败: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        logger.info("删除用户开始，用户ID: {}", id);
        try {
            User existingUser = userService.getById(id);
            if (existingUser != null) {
                userService.delete(id);
                logger.info("删除用户成功，用户ID: {}", id);
                return Result.success("删除成功");
            } else {
                logger.warn("删除用户失败，用户不存在，用户ID: {}", id);
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            logger.error("删除用户失败，用户ID: {}", id, e);
            return Result.error("删除失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/updateStatus")
    public Result updateStatus(@RequestBody Map<String, Object> params) {
        logger.info("更新用户状态开始");
        try {
            // 类型检查，避免ClassCastException
            Object idObj = params.get("id");
            Object statusObj = params.get("status");
            
            if (idObj == null || statusObj == null) {
                return Result.error("参数不能为空");
            }
            
            Long id = null;
            Integer status = null;
            
            // 处理id参数
            if (idObj instanceof Number) {
                id = ((Number) idObj).longValue();
            } else if (idObj instanceof String) {
                try {
                    id = Long.parseLong((String) idObj);
                } catch (NumberFormatException e) {
                    return Result.error("ID参数格式错误");
                }
            } else {
                return Result.error("ID参数类型错误");
            }
            
            // 处理status参数
            if (statusObj instanceof Number) {
                status = ((Number) statusObj).intValue();
            } else if (statusObj instanceof String) {
                try {
                    status = Integer.parseInt((String) statusObj);
                } catch (NumberFormatException e) {
                    return Result.error("状态参数格式错误");
                }
            } else {
                return Result.error("状态参数类型错误");
            }
            
            User existingUser = userService.getById(id);
            if (existingUser != null) {
                userService.updateStatus(id, status);
                logger.info("更新用户状态成功，用户ID: {}, 状态: {}", id, status);
                return Result.success("状态更新成功");
            } else {
                logger.warn("更新用户状态失败，用户不存在，用户ID: {}", id);
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            logger.error("更新用户状态失败", e);
            return Result.error("状态更新失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/batchDelete")
    public Result batchDelete(@RequestBody Map<String, List<Long>> params) {
        logger.info("批量删除用户开始");
        try {
            List<Long> ids = params.get("ids");
            if (ids != null && !ids.isEmpty()) {
                for (Long id : ids) {
                    userService.delete(id);
                }
                logger.info("批量删除用户成功，删除用户数: {}", ids.size());
                return Result.success("批量删除成功");
            } else {
                return Result.error("请选择要删除的用户");
            }
        } catch (Exception e) {
            logger.error("批量删除用户失败", e);
            return Result.error("批量删除失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/batchUpdateStatus")
    public Result batchUpdateStatus(@RequestBody Map<String, Object> params) {
        logger.info("批量更新用户状态开始");
        try {
            // 类型检查
            Object idsObj = params.get("ids");
            Object statusObj = params.get("status");
            
            if (idsObj == null || statusObj == null) {
                return Result.error("参数不能为空");
            }
            
            List<Long> ids = null;
            Integer status = null;
            
            // 处理ids参数
            if (idsObj instanceof List) {
                ids = new java.util.ArrayList<>();
                for (Object item : (List<?>) idsObj) {
                    if (item instanceof Number) {
                        ids.add(((Number) item).longValue());
                    } else if (item instanceof String) {
                        try {
                            ids.add(Long.parseLong((String) item));
                        } catch (NumberFormatException e) {
                            return Result.error("ID参数格式错误");
                        }
                    } else {
                        return Result.error("ID参数类型错误");
                    }
                }
            } else {
                return Result.error("ids参数类型错误");
            }
            
            // 处理status参数
            if (statusObj instanceof Number) {
                status = ((Number) statusObj).intValue();
            } else if (statusObj instanceof String) {
                try {
                    status = Integer.parseInt((String) statusObj);
                } catch (NumberFormatException e) {
                    return Result.error("状态参数格式错误");
                }
            } else {
                return Result.error("状态参数类型错误");
            }
            
            if (ids != null && !ids.isEmpty()) {
                for (Long id : ids) {
                    userService.updateStatus(id, status);
                }
                logger.info("批量更新用户状态成功，更新用户数: {}", ids.size());
                return Result.success("批量状态更新成功");
            } else {
                return Result.error("请选择要更新的用户");
            }
        } catch (Exception e) {
            logger.error("批量更新用户状态失败", e);
            return Result.error("批量状态更新失败: " + e.getMessage());
        }
    }
}
