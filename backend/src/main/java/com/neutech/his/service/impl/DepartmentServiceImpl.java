package com.neutech.his.service.impl;

import com.neutech.his.entity.Department;
import com.neutech.his.mapper.DepartmentMapper;
import com.neutech.his.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    @Transactional
    public Department addDepartment(Department department) {
        if (department.getStatus() == null) {
            department.setStatus(1);
        }
        department.setCreateTime(LocalDateTime.now());
        department.setUpdateTime(LocalDateTime.now());
        departmentMapper.insert(department);
        return department;
    }

    @Override
    @Transactional
    public Department updateDepartment(Department department) {
        department.setUpdateTime(LocalDateTime.now());
        departmentMapper.update(department);
        return departmentMapper.selectById(department.getId());
    }

    @Override
    @Transactional
    public boolean deleteDepartment(Long id) {
        return departmentMapper.deleteById(id) > 0;
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentMapper.selectById(id);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentMapper.selectAll();
    }
}