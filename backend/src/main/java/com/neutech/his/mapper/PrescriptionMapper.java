package com.neutech.his.mapper;

import com.neutech.his.entity.Prescription;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PrescriptionMapper {
    
    int insert(Prescription prescription);
    
    int update(Prescription prescription);
    
    int deleteById(Long id);
    
    Prescription selectById(Long id);
    
    List<Prescription> selectByPatientId(Long patientId);
    
    List<Prescription> selectByRecordId(Long recordId);
    
    List<Prescription> selectAll();
}