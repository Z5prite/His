package com.neutech.his.controller;

import com.neutech.his.common.Result;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @RequestMapping("/index")
    public Result index() {
        return Result.success("系统管理页面");
    }
}
