package com.neutech.his.mapper;

import com.neutech.his.entity.Registration;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface RegistrationMapper {
    
    int insert(Registration registration);
    
    int update(Registration registration);
    
    int deleteById(Long id);
    
    Registration selectById(Long id);
    
    List<Registration> selectByPatientId(Long patientId);
    
    List<Registration> selectByDoctorId(Long doctorId);
    
    List<Registration> selectByDate(@Param("date") String date);
    
    List<Registration> selectAll();
}