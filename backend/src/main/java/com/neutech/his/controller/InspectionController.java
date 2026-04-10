package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Inspection;
import com.neutech.his.service.InspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inspection")
@CrossOrigin
public class InspectionController {

    @Autowired
    private InspectionService inspectionService;

    @PostMapping("/add")
    public Result<Inspection> addInspection(@RequestBody Inspection inspection) {
        return Result.success(inspectionService.addInspection(inspection));
    }

    @PostMapping("/update")
    public Result<Inspection> updateInspection(@RequestBody Inspection inspection) {
        return Result.success(inspectionService.updateInspection(inspection));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteInspection(@PathVariable Long id) {
        return Result.success(inspectionService.deleteInspection(id));
    }

    @GetMapping("/get/{id}")
    public Result<Inspection> getInspectionById(@PathVariable Long id) {
        return Result.success(inspectionService.getInspectionById(id));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Inspection>> getInspectionsByPatientId(@PathVariable Long patientId) {
        return Result.success(inspectionService.getInspectionsByPatientId(patientId));
    }

    @GetMapping("/listByRecord/{recordId}")
    public Result<List<Inspection>> getInspectionsByRecordId(@PathVariable Long recordId) {
        return Result.success(inspectionService.getInspectionsByRecordId(recordId));
    }
}