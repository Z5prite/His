package com.neutech.his.service.impl;

import com.neutech.his.entity.Registration;
import com.neutech.his.mapper.RegistrationMapper;
import com.neutech.his.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationMapper registrationMapper;

    @Override
    @Transactional
    public Registration addRegistration(Registration registration) {
        if (registration.getRegNo() == null || registration.getRegNo().isEmpty()) {
            String regNo = "R" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            registration.setRegNo(regNo);
        }
        if (registration.getRegDate() == null) {
            registration.setRegDate(LocalDate.now());
        }
        if (registration.getRegFee() == null) {
            registration.setRegFee(new BigDecimal("10.00"));
        }
        if (registration.getStatus() == null) {
            registration.setStatus(1);
        }
        registration.setCreateTime(LocalDateTime.now());
        registration.setUpdateTime(LocalDateTime.now());
        registrationMapper.insert(registration);
        return registrationMapper.selectById(registration.getId());
    }

    @Override
    @Transactional
    public Registration updateRegistration(Registration registration) {
        registration.setUpdateTime(LocalDateTime.now());
        registrationMapper.update(registration);
        return registrationMapper.selectById(registration.getId());
    }

    @Override
    @Transactional
    public boolean cancelRegistration(Long id) {
        Registration registration = registrationMapper.selectById(id);
        if (registration != null && registration.getStatus() == 1) {
            registration.setStatus(4);
            registration.setUpdateTime(LocalDateTime.now());
            return registrationMapper.update(registration) > 0;
        }
        return false;
    }

    @Override
    public Registration getRegistrationById(Long id) {
        return registrationMapper.selectById(id);
    }

    @Override
    public List<Registration> getRegistrationsByPatientId(Long patientId) {
        return registrationMapper.selectByPatientId(patientId);
    }

    @Override
    public List<Registration> getRegistrationsByDoctorId(Long doctorId) {
        return registrationMapper.selectByDoctorId(doctorId);
    }

    @Override
    public List<Registration> getRegistrationsByDate(String date) {
        return registrationMapper.selectByDate(date);
    }
    
    @Override
    public List<Registration> getAllRegistrations() {
        return registrationMapper.selectAll();
    }
}