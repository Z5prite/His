package com.neutech.his.mapper;

import com.neutech.his.entity.Test;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface TestMapper {
    
    int insert(Test test);
    
    int update(Test test);
    
    int deleteById(Long id);
    
    Test selectById(Long id);
    
    List<Test> selectByPatientId(Long patientId);
    
    List<Test> selectByRecordId(Long recordId);
}