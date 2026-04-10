package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Department;
import com.neutech.his.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/department")
@CrossOrigin
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/add")
    public Result<Department> addDepartment(@RequestBody Department department) {
        return Result.success(departmentService.addDepartment(department));
    }

    @PostMapping("/update")
    public Result<Department> updateDepartment(@RequestBody Department department) {
        return Result.success(departmentService.updateDepartment(department));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteDepartment(@PathVariable Long id) {
        return Result.success(departmentService.deleteDepartment(id));
    }

    @GetMapping("/get/{id}")
    public Result<Department> getDepartmentById(@PathVariable Long id) {
        return Result.success(departmentService.getDepartmentById(id));
    }

    @GetMapping("/list")
    public Result<List<Department>> getAllDepartments() {
        return Result.success(departmentService.getAllDepartments());
    }
}