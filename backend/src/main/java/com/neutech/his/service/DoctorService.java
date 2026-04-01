package com.neutech.his.service;

import com.neutech.his.entity.Doctor;
import java.util.List;

public interface DoctorService {
    
    Doctor addDoctor(Doctor doctor);
    
    Doctor updateDoctor(Doctor doctor);
    
    boolean deleteDoctor(Long id);
    
    Doctor getDoctorById(Long id);
    
    List<Doctor> getAllDoctors();
    
    List<Doctor> getDoctorsByDeptId(Long deptId);
}