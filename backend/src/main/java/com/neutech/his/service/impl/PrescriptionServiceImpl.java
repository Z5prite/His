package com.neutech.his.service.impl;

import com.neutech.his.entity.Prescription;
import com.neutech.his.entity.PrescriptionItem;
import com.neutech.his.mapper.PrescriptionMapper;
import com.neutech.his.mapper.PrescriptionItemMapper;
import com.neutech.his.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionMapper prescriptionMapper;

    @Autowired
    private PrescriptionItemMapper prescriptionItemMapper;

    @Override
    @Transactional
    public Prescription addPrescription(Prescription prescription) {
        if (prescription.getPrescriptionNo() == null || prescription.getPrescriptionNo().isEmpty()) {
            String prescriptionNo = "RX" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            prescription.setPrescriptionNo(prescriptionNo);
        }
        if (prescription.getStatus() == null) {
            prescription.setStatus(1);
        }
        prescription.setCreateTime(LocalDateTime.now());
        prescription.setUpdateTime(LocalDateTime.now());
        prescriptionMapper.insert(prescription);
        return prescriptionMapper.selectById(prescription.getId());
    }

    @Override
    @Transactional
    public Prescription updatePrescription(Prescription prescription) {
        prescription.setUpdateTime(LocalDateTime.now());
        prescriptionMapper.update(prescription);
        return prescriptionMapper.selectById(prescription.getId());
    }

    @Override
    @Transactional
    public boolean deletePrescription(Long id) {
        return prescriptionMapper.deleteById(id) > 0;
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        return prescriptionMapper.selectById(id);
    }

    @Override
    public List<Prescription> getPrescriptionsByPatientId(Long patientId) {
        return prescriptionMapper.selectByPatientId(patientId);
    }

    @Override
    public List<Prescription> getPrescriptionsByRecordId(Long recordId) {
        return prescriptionMapper.selectByRecordId(recordId);
    }

    @Override
    @Transactional
    public PrescriptionItem addPrescriptionItem(PrescriptionItem item) {
        item.setCreateTime(LocalDateTime.now());
        prescriptionItemMapper.insert(item);
        return item;
    }

    @Override
    public List<PrescriptionItem> getPrescriptionItems(Long prescriptionId) {
        return prescriptionItemMapper.selectByPrescriptionId(prescriptionId);
    }
    
    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionMapper.selectAll();
    }
}