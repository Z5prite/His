package com.neutech.his.service.impl;

import com.neutech.his.entity.MedicalRecord;
import com.neutech.his.mapper.MedicalRecordMapper;
import com.neutech.his.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordMapper medicalRecordMapper;

    @Override
    @Transactional
    public MedicalRecord addMedicalRecord(MedicalRecord medicalRecord) {
        if (medicalRecord.getRecordNo() == null || medicalRecord.getRecordNo().isEmpty()) {
            String recordNo = "MR" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            medicalRecord.setRecordNo(recordNo);
        }
        if (medicalRecord.getStatus() == null) {
            medicalRecord.setStatus(1);
        }
        medicalRecord.setCreateTime(LocalDateTime.now());
        medicalRecord.setUpdateTime(LocalDateTime.now());
        medicalRecordMapper.insert(medicalRecord);
        return medicalRecordMapper.selectById(medicalRecord.getId());
    }

    @Override
    @Transactional
    public MedicalRecord updateMedicalRecord(MedicalRecord medicalRecord) {
        medicalRecord.setUpdateTime(LocalDateTime.now());
        medicalRecordMapper.update(medicalRecord);
        return medicalRecordMapper.selectById(medicalRecord.getId());
    }

    @Override
    @Transactional
    public boolean deleteMedicalRecord(Long id) {
        return medicalRecordMapper.deleteById(id) > 0;
    }

    @Override
    public MedicalRecord getMedicalRecordById(Long id) {
        return medicalRecordMapper.selectById(id);
    }

    @Override
    public MedicalRecord getMedicalRecordByRegId(Long regId) {
        return medicalRecordMapper.selectByRegId(regId);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId) {
        return medicalRecordMapper.selectByPatientId(patientId);
    }

    @Override
    public List<MedicalRecord> getMedicalRecordsByDoctorId(Long doctorId) {
        return medicalRecordMapper.selectByDoctorId(doctorId);
    }
}