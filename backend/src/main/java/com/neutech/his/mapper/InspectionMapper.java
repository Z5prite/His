package com.neutech.his.mapper;

import com.neutech.his.entity.Inspection;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface InspectionMapper {
    
    int insert(Inspection inspection);
    
    int update(Inspection inspection);
    
    int deleteById(Long id);
    
    Inspection selectById(Long id);
    
    List<Inspection> selectByPatientId(Long patientId);
    
    List<Inspection> selectByRecordId(Long recordId);
}