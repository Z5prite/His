package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Role;
import com.neutech.his.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/role")
public class RoleController {
    
    private static final Logger logger = LoggerFactory.getLogger(RoleController.class);
    
    @Autowired
    private RoleService roleService;
    
    @GetMapping("/list")
    public Result list(@RequestParam(defaultValue = "1") int page, 
                      @RequestParam(defaultValue = "10") int pageSize, 
                      @RequestParam(required = false) String keyword) {
        logger.info("角色列表查询开始，page: {}, pageSize: {}, keyword: {}", page, pageSize, keyword);
        try {
            List<Role> roles = roleService.getByPage(keyword, page, pageSize);
            int total = roleService.getCount(keyword);
            
            Map<String, Object> result = Map.of("list", roles, "total", total);
            logger.info("角色列表查询结束，返回角色数: {}, 总角色数: {}", roles.size(), total);
            return Result.success(result);
        } catch (Exception e) {
            logger.error("角色列表查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/add")
    public Result add(@RequestBody Role role) {
        logger.info("添加角色开始，角色名称: {}", role.getRoleName());
        try {
            roleService.add(role);
            logger.info("添加角色成功");
            return Result.success("添加成功");
        } catch (Exception e) {
            logger.error("添加角色失败", e);
            return Result.error("添加失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/update")
    public Result update(@RequestBody Role role) {
        logger.info("更新角色开始，角色ID: {}", role.getId());
        try {
            Role existingRole = roleService.getById(role.getId());
            if (existingRole != null) {
                roleService.update(role);
                logger.info("更新角色成功，角色ID: {}", role.getId());
                return Result.success("更新成功");
            } else {
                logger.warn("更新角色失败，角色不存在，角色ID: {}", role.getId());
                return Result.error("角色不存在");
            }
        } catch (Exception e) {
            logger.error("更新角色失败，角色ID: {}", role.getId(), e);
            return Result.error("更新失败: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        logger.info("删除角色开始，角色ID: {}", id);
        try {
            Role existingRole = roleService.getById(id);
            if (existingRole != null) {
                roleService.delete(id);
                logger.info("删除角色成功，角色ID: {}", id);
                return Result.success("删除成功");
            } else {
                logger.warn("删除角色失败，角色不存在，角色ID: {}", id);
                return Result.error("角色不存在");
            }
        } catch (Exception e) {
            logger.error("删除角色失败，角色ID: {}", id, e);
            return Result.error("删除失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/updateStatus")
    public Result updateStatus(@RequestBody Map<String, Object> params) {
        logger.info("更新角色状态开始");
        try {
            // 类型检查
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
            
            Role existingRole = roleService.getById(id);
            if (existingRole != null) {
                roleService.updateStatus(id, status);
                logger.info("更新角色状态成功，角色ID: {}, 状态: {}", id, status);
                return Result.success("状态更新成功");
            } else {
                logger.warn("更新角色状态失败，角色不存在，角色ID: {}", id);
                return Result.error("角色不存在");
            }
        } catch (Exception e) {
            logger.error("更新角色状态失败", e);
            return Result.error("状态更新失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/batchDelete")
    public Result batchDelete(@RequestBody Map<String, List<Long>> params) {
        logger.info("批量删除角色开始");
        try {
            List<Long> ids = params.get("ids");
            if (ids != null && !ids.isEmpty()) {
                for (Long id : ids) {
                    roleService.delete(id);
                }
                logger.info("批量删除角色成功，删除角色数: {}", ids.size());
                return Result.success("批量删除成功");
            } else {
                return Result.error("请选择要删除的角色");
            }
        } catch (Exception e) {
            logger.error("批量删除角色失败", e);
            return Result.error("批量删除失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/batchUpdateStatus")
    public Result batchUpdateStatus(@RequestBody Map<String, Object> params) {
        logger.info("批量更新角色状态开始");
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
                    roleService.updateStatus(id, status);
                }
                logger.info("批量更新角色状态成功，更新角色数: {}", ids.size());
                return Result.success("批量状态更新成功");
            } else {
                return Result.error("请选择要更新的角色");
            }
        } catch (Exception e) {
            logger.error("批量更新角色状态失败", e);
            return Result.error("批量状态更新失败: " + e.getMessage());
        }
    }
}