package com.neutech.his.controller;

import com.neutech.his.common.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/admin/statistics")
public class StatisticsController {
    
    private static final Logger logger = LoggerFactory.getLogger(StatisticsController.class);
    
    @GetMapping("/registration")
    public Result registrationStatistics() {
        logger.info("挂号趋势统计开始");
        try {
            // 挂号趋势数据
            List<Map<String, Object>> data = new ArrayList<>();
            
            data.add(Map.of("date", "2026-03-25", "count", 120));
            data.add(Map.of("date", "2026-03-26", "count", 135));
            data.add(Map.of("date", "2026-03-27", "count", 142));
            data.add(Map.of("date", "2026-03-28", "count", 118));
            data.add(Map.of("date", "2026-03-29", "count", 156));
            data.add(Map.of("date", "2026-03-30", "count", 168));
            data.add(Map.of("date", "2026-03-31", "count", 145));
            
            logger.info("挂号趋势统计结束，数据点数量: {}", data.size());
            return Result.success(data);
        } catch (Exception e) {
            logger.error("挂号趋势统计失败", e);
            return Result.error("统计失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/department")
    public Result departmentStatistics() {
        // 科室分布数据
        List<Map<String, Object>> data = new ArrayList<>();
        
        data.add(Map.of("name", "内科", "value", 350));
        data.add(Map.of("name", "外科", "value", 280));
        data.add(Map.of("name", "儿科", "value", 220));
        data.add(Map.of("name", "妇产科", "value", 180));
        data.add(Map.of("name", "眼科", "value", 120));
        data.add(Map.of("name", "耳鼻喉科", "value", 90));
        
        return Result.success(data);
    }
    
    @GetMapping("/income")
    public Result incomeStatistics() {
        // 收入分析数据
        List<Map<String, Object>> data = new ArrayList<>();
        
        data.add(Map.of("month", "2026-01", "income", 125000));
        data.add(Map.of("month", "2026-02", "income", 132000));
        data.add(Map.of("month", "2026-03", "income", 148000));
        data.add(Map.of("month", "2026-04", "income", 156000));
        data.add(Map.of("month", "2026-05", "income", 162000));
        data.add(Map.of("month", "2026-06", "income", 175000));
        
        return Result.success(data);
    }
    
    @GetMapping("/doctor")
    public Result doctorStatistics() {
        // 医生工作量数据
        List<Map<String, Object>> data = new ArrayList<>();
        
        data.add(Map.of("name", "张医生", "count", 120));
        data.add(Map.of("name", "李医生", "count", 105));
        data.add(Map.of("name", "王医生", "count", 98));
        data.add(Map.of("name", "赵医生", "count", 112));
        data.add(Map.of("name", "刘医生", "count", 95));
        
        return Result.success(data);
    }
    
    @GetMapping("/overview")
    public Result overview() {
        logger.info("系统概览数据查询开始");
        try {
            // 系统概览数据
            Map<String, Object> data = new ConcurrentHashMap<>();
            
            data.put("totalUsers", 120);
            data.put("totalPatients", 3500);
            data.put("totalRegistrations", 8500);
            data.put("totalPrescriptions", 6200);
            data.put("totalIncome", 850000);
            data.put("todayRegistrations", 156);
            data.put("todayIncome", 28000);
            
            logger.info("系统概览数据查询结束");
            return Result.success(data);
        } catch (Exception e) {
            logger.error("系统概览数据查询失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/export")
    public Result export() {
        logger.info("数据导出开始");
        try {
            // 模拟导出数据
            Map<String, Object> data = new ConcurrentHashMap<>();
            data.put("message", "数据导出成功");
            logger.info("数据导出结束");
            return Result.success(data);
        } catch (Exception e) {
            logger.error("数据导出失败", e);
            return Result.error("导出失败: " + e.getMessage());
        }
    }
    
    @GetMapping("/generateReport")
    public Result generateReport(@RequestParam String reportType, @RequestParam String format) {
        logger.info("报表生成开始，报表类型: {}, 格式: {}", reportType, format);
        try {
            // 模拟报表生成
            Map<String, Object> data = new ConcurrentHashMap<>();
            data.put("message", "报表生成成功");
            data.put("reportType", reportType);
            data.put("format", format);
            logger.info("报表生成结束");
            return Result.success(data);
        } catch (Exception e) {
            logger.error("报表生成失败", e);
            return Result.error("生成失败: " + e.getMessage());
        }
    }
}
