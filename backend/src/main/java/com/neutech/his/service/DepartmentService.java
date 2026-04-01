package com.neutech.his.service;

import com.neutech.his.entity.Department;
import java.util.List;

public interface DepartmentService {
    
    Department addDepartment(Department department);
    
    Department updateDepartment(Department department);
    
    boolean deleteDepartment(Long id);
    
    Department getDepartmentById(Long id);
    
    List<Department> getAllDepartments();
}