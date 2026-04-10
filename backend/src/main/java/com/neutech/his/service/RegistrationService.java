package com.neutech.his.service;

import com.neutech.his.entity.Registration;
import java.util.List;

public interface RegistrationService {
    
    Registration addRegistration(Registration registration);
    
    Registration updateRegistration(Registration registration);
    
    boolean cancelRegistration(Long id);
    
    Registration getRegistrationById(Long id);
    
    List<Registration> getRegistrationsByPatientId(Long patientId);
    
    List<Registration> getRegistrationsByDoctorId(Long doctorId);
    
    List<Registration> getRegistrationsByDate(String date);
    
    List<Registration> getAllRegistrations();
}