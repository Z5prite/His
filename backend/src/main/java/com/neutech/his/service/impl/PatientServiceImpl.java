package com.neutech.his.service.impl;

import com.neutech.his.entity.Patient;
import com.neutech.his.mapper.PatientMapper;
import com.neutech.his.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientMapper patientMapper;

    @Override
    @Transactional
    public Patient addPatient(Patient patient) {
        if (patient.getPatientNo() == null || patient.getPatientNo().isEmpty()) {
            String patientNo = "P" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            patient.setPatientNo(patientNo);
        }
        patient.setCreateTime(LocalDateTime.now());
        patient.setUpdateTime(LocalDateTime.now());
        patientMapper.insert(patient);
        return patient;
    }

    @Override
    @Transactional
    public Patient updatePatient(Patient patient) {
        patient.setUpdateTime(LocalDateTime.now());
        patientMapper.update(patient);
        return patientMapper.selectById(patient.getId());
    }

    @Override
    @Transactional
    public boolean deletePatient(Long id) {
        return patientMapper.deleteById(id) > 0;
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientMapper.selectById(id);
    }

    @Override
    public Patient getPatientByPatientNo(String patientNo) {
        return patientMapper.selectByPatientNo(patientNo);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientMapper.selectAll();
    }

    @Override
    public List<Patient> searchPatients(String name, String phone) {
        return patientMapper.selectByCondition(name, phone);
    }
}