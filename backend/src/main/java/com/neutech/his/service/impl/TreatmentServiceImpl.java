package com.neutech.his.service.impl;

import com.neutech.his.entity.Treatment;
import com.neutech.his.mapper.TreatmentMapper;
import com.neutech.his.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class TreatmentServiceImpl implements TreatmentService {

    @Autowired
    private TreatmentMapper treatmentMapper;

    @Override
    @Transactional
    public Treatment addTreatment(Treatment treatment) {
        if (treatment.getTreatmentNo() == null || treatment.getTreatmentNo().isEmpty()) {
            String treatmentNo = "TRT" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            treatment.setTreatmentNo(treatmentNo);
        }
        if (treatment.getStatus() == null) {
            treatment.setStatus(1);
        }
        treatment.setCreateTime(LocalDateTime.now());
        treatment.setUpdateTime(LocalDateTime.now());
        treatmentMapper.insert(treatment);
        return treatmentMapper.selectById(treatment.getId());
    }

    @Override
    @Transactional
    public Treatment updateTreatment(Treatment treatment) {
        treatment.setUpdateTime(LocalDateTime.now());
        treatmentMapper.update(treatment);
        return treatmentMapper.selectById(treatment.getId());
    }

    @Override
    @Transactional
    public boolean deleteTreatment(Long id) {
        return treatmentMapper.deleteById(id) > 0;
    }

    @Override
    public Treatment getTreatmentById(Long id) {
        return treatmentMapper.selectById(id);
    }

    @Override
    public List<Treatment> getTreatmentsByPatientId(Long patientId) {
        return treatmentMapper.selectByPatientId(patientId);
    }

    @Override
    public List<Treatment> getTreatmentsByRecordId(Long recordId) {
        return treatmentMapper.selectByRecordId(recordId);
    }
}