package com.neutech.his.service;

import com.neutech.his.entity.Medicine;
import java.util.List;

public interface MedicineService {
    
    Medicine addMedicine(Medicine medicine);
    
    Medicine updateMedicine(Medicine medicine);
    
    boolean deleteMedicine(Long id);
    
    Medicine getMedicineById(Long id);
    
    List<Medicine> getAllMedicines();
    
    boolean updateStock(Long id, Integer quantity);
}