package com.neutech.his.mapper;

import com.neutech.his.entity.Patient;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface PatientMapper {
    
    int insert(Patient patient);
    
    int update(Patient patient);
    
    int deleteById(Long id);
    
    Patient selectById(Long id);
    
    Patient selectByPatientNo(String patientNo);
    
    List<Patient> selectAll();
    
    List<Patient> selectByCondition(@Param("name") String name, @Param("phone") String phone);
}