package com.neutech.his.mapper;

import com.neutech.his.entity.Treatment;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TreatmentMapper {
    
    int insert(Treatment treatment);
    
    int update(Treatment treatment);
    
    int deleteById(Long id);
    
    Treatment selectById(Long id);
    
    List<Treatment> selectByPatientId(Long patientId);
    
    List<Treatment> selectByRecordId(Long recordId);
}