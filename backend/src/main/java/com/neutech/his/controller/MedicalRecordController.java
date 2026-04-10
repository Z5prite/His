package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.MedicalRecord;
import com.neutech.his.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicalRecord")
@CrossOrigin
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping("/add")
    public Result<MedicalRecord> addMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        return Result.success(medicalRecordService.addMedicalRecord(medicalRecord));
    }

    @PostMapping("/update")
    public Result<MedicalRecord> updateMedicalRecord(@RequestBody MedicalRecord medicalRecord) {
        return Result.success(medicalRecordService.updateMedicalRecord(medicalRecord));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteMedicalRecord(@PathVariable Long id) {
        return Result.success(medicalRecordService.deleteMedicalRecord(id));
    }

    @GetMapping("/get/{id}")
    public Result<MedicalRecord> getMedicalRecordById(@PathVariable Long id) {
        return Result.success(medicalRecordService.getMedicalRecordById(id));
    }

    @GetMapping("/getByReg/{regId}")
    public Result<MedicalRecord> getMedicalRecordByRegId(@PathVariable Long regId) {
        return Result.success(medicalRecordService.getMedicalRecordByRegId(regId));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<MedicalRecord>> getMedicalRecordsByPatientId(@PathVariable Long patientId) {
        return Result.success(medicalRecordService.getMedicalRecordsByPatientId(patientId));
    }

    @GetMapping("/listByDoctor/{doctorId}")
    public Result<List<MedicalRecord>> getMedicalRecordsByDoctorId(@PathVariable Long doctorId) {
        return Result.success(medicalRecordService.getMedicalRecordsByDoctorId(doctorId));
    }
}