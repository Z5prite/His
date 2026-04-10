package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Test;
import com.neutech.his.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/test")
@CrossOrigin
public class TestController {

    @Autowired
    private TestService testService;

    @PostMapping("/add")
    public Result<Test> addTest(@RequestBody Test test) {
        return Result.success(testService.addTest(test));
    }

    @PostMapping("/update")
    public Result<Test> updateTest(@RequestBody Test test) {
        return Result.success(testService.updateTest(test));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteTest(@PathVariable Long id) {
        return Result.success(testService.deleteTest(id));
    }

    @GetMapping("/get/{id}")
    public Result<Test> getTestById(@PathVariable Long id) {
        return Result.success(testService.getTestById(id));
    }

    @GetMapping("/listByPatient/{patientId}")
    public Result<List<Test>> getTestsByPatientId(@PathVariable Long patientId) {
        return Result.success(testService.getTestsByPatientId(patientId));
    }

    @GetMapping("/listByRecord/{recordId}")
    public Result<List<Test>> getTestsByRecordId(@PathVariable Long recordId) {
        return Result.success(testService.getTestsByRecordId(recordId));
    }
}