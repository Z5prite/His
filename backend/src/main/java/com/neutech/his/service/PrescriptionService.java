package com.neutech.his.service;

import com.neutech.his.entity.Prescription;
import com.neutech.his.entity.PrescriptionItem;
import java.util.List;

public interface PrescriptionService {
    
    Prescription addPrescription(Prescription prescription);
    
    Prescription updatePrescription(Prescription prescription);
    
    boolean deletePrescription(Long id);
    
    Prescription getPrescriptionById(Long id);
    
    List<Prescription> getPrescriptionsByPatientId(Long patientId);
    
    List<Prescription> getPrescriptionsByRecordId(Long recordId);
    
    PrescriptionItem addPrescriptionItem(PrescriptionItem item);
    
    List<PrescriptionItem> getPrescriptionItems(Long prescriptionId);
    
    List<Prescription> getAllPrescriptions();
}