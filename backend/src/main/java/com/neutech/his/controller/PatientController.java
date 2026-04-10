package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Patient;
import com.neutech.his.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/add")
    public Result<Patient> addPatient(@RequestBody Patient patient) {
        return Result.success(patientService.addPatient(patient));
    }

    @PostMapping("/update")
    public Result<Patient> updatePatient(@RequestBody Patient patient) {
        return Result.success(patientService.updatePatient(patient));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deletePatient(@PathVariable Long id) {
        return Result.success(patientService.deletePatient(id));
    }

    @GetMapping("/get/{id}")
    public Result<Patient> getPatientById(@PathVariable Long id) {
        return Result.success(patientService.getPatientById(id));
    }

    @GetMapping("/getByNo/{patientNo}")
    public Result<Patient> getPatientByPatientNo(@PathVariable String patientNo) {
        return Result.success(patientService.getPatientByPatientNo(patientNo));
    }

    @GetMapping("/list")
    public Result<List<Patient>> getAllPatients() {
        return Result.success(patientService.getAllPatients());
    }

    @GetMapping("/search")
    public Result<List<Patient>> searchPatients(@RequestParam(required = false) String name,
                                                @RequestParam(required = false) String phone) {
        return Result.success(patientService.searchPatients(name, phone));
    }
}