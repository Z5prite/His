package com.neutech.his.service;

import com.neutech.his.entity.Treatment;
import java.util.List;

public interface TreatmentService {
    
    Treatment addTreatment(Treatment treatment);
    
    Treatment updateTreatment(Treatment treatment);
    
    boolean deleteTreatment(Long id);
    
    Treatment getTreatmentById(Long id);
    
    List<Treatment> getTreatmentsByPatientId(Long patientId);
    
    List<Treatment> getTreatmentsByRecordId(Long recordId);
}