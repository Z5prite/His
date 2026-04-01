package com.neutech.his.service;

import com.neutech.his.entity.Patient;
import java.util.List;

public interface PatientService {
    
    Patient addPatient(Patient patient);
    
    Patient updatePatient(Patient patient);
    
    boolean deletePatient(Long id);
    
    Patient getPatientById(Long id);
    
    Patient getPatientByPatientNo(String patientNo);
    
    List<Patient> getAllPatients();
    
    List<Patient> searchPatients(String name, String phone);
}