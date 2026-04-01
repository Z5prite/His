package com.neutech.his.mapper;

import com.neutech.his.entity.Doctor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DoctorMapper {
    
    int insert(Doctor doctor);
    
    int update(Doctor doctor);
    
    int deleteById(Long id);
    
    Doctor selectById(Long id);
    
    List<Doctor> selectAll();
    
    List<Doctor> selectByDeptId(Long deptId);
}