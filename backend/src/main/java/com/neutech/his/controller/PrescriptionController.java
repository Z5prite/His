package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Prescription;
import com.neutech.his.entity.PrescriptionItem;
import com.neutech.his.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/prescription")
@CrossOrigin
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping("/add")
    public Result<Prescription> addPrescription(@RequestBody Prescription prescription) {
        return Result.success(prescriptionService.addPrescription(prescription));
    }

    @PostMapping("/update")
    public Result<Prescription> updatePrescription(@RequestBody Prescription prescription) {
        return Result.success(prescriptionService.updatePrescription(prescription));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deletePrescription(@PathVariable Long id) {
        return Result.success(prescriptionService.deletePrescription(id));
    }

    @GetMapping("/get/{id}")
    public Result<Prescription> getPrescriptionById(@PathVariable Long id) {
        return Result.success(prescriptionService.getPrescriptionById(id));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Prescription>> getPrescriptionsByPatientId(@PathVariable Long patientId) {
        return Result.success(prescriptionService.getPrescriptionsByPatientId(patientId));
    }

    @GetMapping("/listByRecord/{recordId}")
    public Result<List<Prescription>> getPrescriptionsByRecordId(@PathVariable Long recordId) {
        return Result.success(prescriptionService.getPrescriptionsByRecordId(recordId));
    }

    @PostMapping("/addItem")
    public Result<PrescriptionItem> addPrescriptionItem(@RequestBody PrescriptionItem item) {
        return Result.success(prescriptionService.addPrescriptionItem(item));
    }

    @GetMapping("/items/{prescriptionId}")
    public Result<List<PrescriptionItem>> getPrescriptionItems(@PathVariable Long prescriptionId) {
        return Result.success(prescriptionService.getPrescriptionItems(prescriptionId));
    }
    
    @GetMapping("/list")
    public Result<List<Prescription>> getAllPrescriptions() {
        return Result.success(prescriptionService.getAllPrescriptions());
    }
}