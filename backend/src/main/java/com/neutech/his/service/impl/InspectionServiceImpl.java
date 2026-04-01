package com.neutech.his.service.impl;

import com.neutech.his.entity.Inspection;
import com.neutech.his.mapper.InspectionMapper;
import com.neutech.his.service.InspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class InspectionServiceImpl implements InspectionService {

    @Autowired
    private InspectionMapper inspectionMapper;

    @Override
    @Transactional
    public Inspection addInspection(Inspection inspection) {
        if (inspection.getInspectionNo() == null || inspection.getInspectionNo().isEmpty()) {
            String inspectionNo = "INS" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            inspection.setInspectionNo(inspectionNo);
        }
        if (inspection.getStatus() == null) {
            inspection.setStatus(1);
        }
        inspection.setCreateTime(LocalDateTime.now());
        inspection.setUpdateTime(LocalDateTime.now());
        inspectionMapper.insert(inspection);
        return inspectionMapper.selectById(inspection.getId());
    }

    @Override
    @Transactional
    public Inspection updateInspection(Inspection inspection) {
        inspection.setUpdateTime(LocalDateTime.now());
        inspectionMapper.update(inspection);
        return inspectionMapper.selectById(inspection.getId());
    }

    @Override
    @Transactional
    public boolean deleteInspection(Long id) {
        return inspectionMapper.deleteById(id) > 0;
    }

    @Override
    public Inspection getInspectionById(Long id) {
        return inspectionMapper.selectById(id);
    }

    @Override
    public List<Inspection> getInspectionsByPatientId(Long patientId) {
        return inspectionMapper.selectByPatientId(patientId);
    }

    @Override
    public List<Inspection> getInspectionsByRecordId(Long recordId) {
        return inspectionMapper.selectByRecordId(recordId);
    }
}