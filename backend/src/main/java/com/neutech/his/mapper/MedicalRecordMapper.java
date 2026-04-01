package com.neutech.his.mapper;

import com.neutech.his.entity.MedicalRecord;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface MedicalRecordMapper {
    
    int insert(MedicalRecord medicalRecord);
    
    int update(MedicalRecord medicalRecord);
    
    int deleteById(Long id);
    
    MedicalRecord selectById(Long id);
    
    MedicalRecord selectByRegId(Long regId);
    
    List<MedicalRecord> selectByPatientId(Long patientId);
    
    List<MedicalRecord> selectByDoctorId(Long doctorId);
}