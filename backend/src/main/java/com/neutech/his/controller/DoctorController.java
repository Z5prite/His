package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Doctor;
import com.neutech.his.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctor")
@CrossOrigin
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/add")
    public Result<Doctor> addDoctor(@RequestBody Doctor doctor) {
        return Result.success(doctorService.addDoctor(doctor));
    }

    @PostMapping("/update")
    public Result<Doctor> updateDoctor(@RequestBody Doctor doctor) {
        return Result.success(doctorService.updateDoctor(doctor));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteDoctor(@PathVariable Long id) {
        return Result.success(doctorService.deleteDoctor(id));
    }

    @GetMapping("/get/{id}")
    public Result<Doctor> getDoctorById(@PathVariable Long id) {
        return Result.success(doctorService.getDoctorById(id));
    }

    @GetMapping("/list")
    public Result<List<Doctor>> getAllDoctors() {
        return Result.success(doctorService.getAllDoctors());
    }

    @GetMapping("/listByDept/{deptId}")
    public Result<List<Doctor>> getDoctorsByDeptId(@PathVariable Long deptId) {
        return Result.success(doctorService.getDoctorsByDeptId(deptId));
    }
}