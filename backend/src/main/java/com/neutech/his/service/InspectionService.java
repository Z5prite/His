package com.neutech.his.service;

import com.neutech.his.entity.Inspection;
import java.util.List;

public interface InspectionService {
    
    Inspection addInspection(Inspection inspection);
    
    Inspection updateInspection(Inspection inspection);
    
    boolean deleteInspection(Long id);
    
    Inspection getInspectionById(Long id);
    
    List<Inspection> getInspectionsByPatientId(Long patientId);
    
    List<Inspection> getInspectionsByRecordId(Long recordId);
}