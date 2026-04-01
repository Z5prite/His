package com.neutech.his.service;

import com.neutech.his.entity.MedicalRecord;
import java.util.List;

public interface MedicalRecordService {
    
    MedicalRecord addMedicalRecord(MedicalRecord medicalRecord);
    
    MedicalRecord updateMedicalRecord(MedicalRecord medicalRecord);
    
    boolean deleteMedicalRecord(Long id);
    
    MedicalRecord getMedicalRecordById(Long id);
    
    MedicalRecord getMedicalRecordByRegId(Long regId);
    
    List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId);
    
    List<MedicalRecord> getMedicalRecordsByDoctorId(Long doctorId);
}