package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Registration;
import com.neutech.his.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registration")
@CrossOrigin
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/add")
    public Result<Registration> addRegistration(@RequestBody Registration registration) {
        return Result.success(registrationService.addRegistration(registration));
    }

    @PostMapping("/update")
    public Result<Registration> updateRegistration(@RequestBody Registration registration) {
        return Result.success(registrationService.updateRegistration(registration));
    }

    @PostMapping("/cancel/{id}")
    public Result<Boolean> cancelRegistration(@PathVariable Long id) {
        return Result.success(registrationService.cancelRegistration(id));
    }

    @GetMapping("/get/{id}")
    public Result<Registration> getRegistrationById(@PathVariable Long id) {
        return Result.success(registrationService.getRegistrationById(id));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Registration>> getRegistrationsByPatientId(@PathVariable Long patientId) {
        return Result.success(registrationService.getRegistrationsByPatientId(patientId));
    }

    @GetMapping("/listByDoctor/{doctorId}")
    public Result<List<Registration>> getRegistrationsByDoctorId(@PathVariable Long doctorId) {
        return Result.success(registrationService.getRegistrationsByDoctorId(doctorId));
    }

    @GetMapping("/listByDate/{date}")
    public Result<List<Registration>> getRegistrationsByDate(@PathVariable String date) {
        return Result.success(registrationService.getRegistrationsByDate(date));
    }
    
    @GetMapping("/list")
    public Result<List<Registration>> getAllRegistrations() {
        return Result.success(registrationService.getAllRegistrations());
    }
}