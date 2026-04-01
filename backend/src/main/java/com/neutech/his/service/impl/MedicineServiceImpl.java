package com.neutech.his.service.impl;

import com.neutech.his.entity.Medicine;
import com.neutech.his.mapper.MedicineMapper;
import com.neutech.his.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineMapper medicineMapper;

    @Override
    @Transactional
    public Medicine addMedicine(Medicine medicine) {
        if (medicine.getStatus() == null) {
            medicine.setStatus(1);
        }
        medicine.setCreateTime(LocalDateTime.now());
        medicine.setUpdateTime(LocalDateTime.now());
        medicineMapper.insert(medicine);
        return medicine;
    }

    @Override
    @Transactional
    public Medicine updateMedicine(Medicine medicine) {
        medicine.setUpdateTime(LocalDateTime.now());
        medicineMapper.update(medicine);
        return medicineMapper.selectById(medicine.getId());
    }

    @Override
    @Transactional
    public boolean deleteMedicine(Long id) {
        return medicineMapper.deleteById(id) > 0;
    }

    @Override
    public Medicine getMedicineById(Long id) {
        return medicineMapper.selectById(id);
    }

    @Override
    public List<Medicine> getAllMedicines() {
        return medicineMapper.selectAll();
    }

    @Override
    @Transactional
    public boolean updateStock(Long id, Integer quantity) {
        return medicineMapper.updateStock(id, quantity) > 0;
    }
}