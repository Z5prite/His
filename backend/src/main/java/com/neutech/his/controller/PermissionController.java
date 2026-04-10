package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Permission;
import com.neutech.his.service.PermissionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/admin/permission")
public class PermissionController {
    
    private static final Logger logger = LoggerFactory.getLogger(PermissionController.class);
    
    @Autowired
    private PermissionService permissionService;
    
    @GetMapping("/tree")
    public Result tree() {
        logger.info("权限树加载开始");
        try {
            List<Permission> permissions = permissionService.buildPermissionTree();
            logger.info("权限树加载结束，权限节点数: {}", permissions.size());
            return Result.success(permissions);
        } catch (Exception e) {
            logger.error("权限树加载失败", e);
            return Result.error("加载失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/children/{id}")
    public Result children(@PathVariable Long id) {
        logger.info("加载子权限开始，父权限ID: {}", id);
        try {
            List<Permission> children = permissionService.getByParentId(id);
            logger.info("加载子权限结束，子权限数: {}", children.size());
            return Result.success(children);
        } catch (Exception e) {
            logger.error("加载子权限失败，父权限ID: {}", id, e);
            return Result.error("加载失败: " + e.getMessage());
        }
    }
}
