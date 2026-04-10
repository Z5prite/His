package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Treatment;
import com.neutech.his.service.TreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/treatment")
@CrossOrigin
public class TreatmentController {

    @Autowired
    private TreatmentService treatmentService;

    @PostMapping("/add")
    public Result<Treatment> addTreatment(@RequestBody Treatment treatment) {
        return Result.success(treatmentService.addTreatment(treatment));
    }

    @PostMapping("/update")
    public Result<Treatment> updateTreatment(@RequestBody Treatment treatment) {
        return Result.success(treatmentService.updateTreatment(treatment));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteTreatment(@PathVariable Long id) {
        return Result.success(treatmentService.deleteTreatment(id));
    }

    @GetMapping("/get/{id}")
    public Result<Treatment> getTreatmentById(@PathVariable Long id) {
        return Result.success(treatmentService.getTreatmentById(id));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Treatment>> getTreatmentsByPatientId(@PathVariable Long patientId) {
        return Result.success(treatmentService.getTreatmentsByPatientId(patientId));
    }

    @GetMapping("/listByRecord/{recordId}")
    public Result<List<Treatment>> getTreatmentsByRecordId(@PathVariable Long recordId) {
        return Result.success(treatmentService.getTreatmentsByRecordId(recordId));
    }
}