package com.neutech.his.service.impl;

import com.neutech.his.entity.Doctor;
import com.neutech.his.mapper.DoctorMapper;
import com.neutech.his.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    @Transactional
    public Doctor addDoctor(Doctor doctor) {
        if (doctor.getDoctorNo() == null || doctor.getDoctorNo().isEmpty()) {
            String doctorNo = "D" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            doctor.setDoctorNo(doctorNo);
        }
        if (doctor.getStatus() == null) {
            doctor.setStatus(1);
        }
        doctor.setCreateTime(LocalDateTime.now());
        doctor.setUpdateTime(LocalDateTime.now());
        doctorMapper.insert(doctor);
        return doctor;
    }

    @Override
    @Transactional
    public Doctor updateDoctor(Doctor doctor) {
        doctor.setUpdateTime(LocalDateTime.now());
        doctorMapper.update(doctor);
        return doctorMapper.selectById(doctor.getId());
    }

    @Override
    @Transactional
    public boolean deleteDoctor(Long id) {
        return doctorMapper.deleteById(id) > 0;
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorMapper.selectById(id);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorMapper.selectAll();
    }

    @Override
    public List<Doctor> getDoctorsByDeptId(Long deptId) {
        return doctorMapper.selectByDeptId(deptId);
    }
}