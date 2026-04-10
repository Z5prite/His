package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.OperationLog;
import com.neutech.his.entity.AuditLog;
import com.neutech.his.service.OperationLogService;
import com.neutech.his.service.AuditLogService;
import com.neutech.his.service.SystemParamService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/admin/system")
public class SystemController {
    
    private static final Logger logger = LoggerFactory.getLogger(SystemController.class);
    
    @Autowired
    private SystemParamService systemParamService;
    
    @Autowired
    private OperationLogService operationLogService;
    
    @Autowired
    private AuditLogService auditLogService;
    
    @GetMapping("/params")
    public Result params() {
        logger.info("系统参数查询开始");
        try {
            Map<String, Object> params = systemParamService.getAllParams();
            logger.info("系统参数查询结束，参数数量: {}", params.size());
            return Result.success(params);
        } catch (Exception e) {
            logger.error("系统参数查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/params")
    public Result updateParams(@RequestBody Map<String, Object> params) {
        logger.info("系统参数更新开始，参数数量: {}", params.size());
        try {
            systemParamService.updateParams(params);
            logger.info("系统参数更新结束");
            return Result.success("系统参数更新成功");
        } catch (Exception e) {
            logger.error("系统参数更新失败", e);
            return Result.error("更新失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/logs")
    public Result logs(@RequestParam(defaultValue = "1") int page, 
                      @RequestParam(defaultValue = "10") int pageSize, 
                      @RequestParam(required = false) String keyword, 
                      @RequestParam(required = false) String type, 
                      @RequestParam(required = false) String startDate, 
                      @RequestParam(required = false) String endDate) {
        logger.info("日志查询开始，页码: {}, 每页大小: {}", page, pageSize);
        try {
            List<OperationLog> pageLogs = operationLogService.getByPage(keyword, type, startDate, endDate, page, pageSize);
            int total = operationLogService.getCount(keyword, type, startDate, endDate);
            logger.info("日志查询结束，总记录数: {}, 当前页记录数: {}", total, pageLogs.size());
            return Result.success(Map.of("list", pageLogs, "total", total));
        } catch (Exception e) {
            logger.error("日志查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/audit")
    public Result audit(@RequestParam(defaultValue = "1") int page, 
                       @RequestParam(defaultValue = "10") int pageSize, 
                       @RequestParam(required = false) String keyword, 
                       @RequestParam(required = false) String module, 
                       @RequestParam(required = false) String startDate, 
                       @RequestParam(required = false) String endDate) {
        logger.info("审计记录查询开始，页码: {}, 每页大小: {}", page, pageSize);
        try {
            List<AuditLog> pageAudits = auditLogService.getByPage(keyword, module, startDate, endDate, page, pageSize);
            int total = auditLogService.getCount(keyword, module, startDate, endDate);
            logger.info("审计记录查询结束，总记录数: {}, 当前页记录数: {}", total, pageAudits.size());
            return Result.success(Map.of("list", pageAudits, "total", total));
        } catch (Exception e) {
            logger.error("审计记录查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/logs/clean")
    public Result cleanLogs() {
        logger.info("日志清理开始");
        try {
            operationLogService.cleanLogs();
            logger.info("日志清理结束");
            return Result.success("日志清理成功");
        } catch (Exception e) {
            logger.error("日志清理失败", e);
            return Result.error("清理失败: " + e.getMessage());
        }
    }
    
    @PostMapping("/audit/clean")
    public Result cleanAudit() {
        logger.info("审计记录清理开始");
        try {
            auditLogService.cleanAudit();
            logger.info("审计记录清理结束");
            return Result.success("审计记录清理成功");
        } catch (Exception e) {
            logger.error("审计记录清理失败", e);
            return Result.error("清理失败: " + e.getMessage());
        }
    }
}
