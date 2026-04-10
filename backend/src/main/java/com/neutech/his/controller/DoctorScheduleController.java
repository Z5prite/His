package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.DoctorSchedule;
import com.neutech.his.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/schedule")
@CrossOrigin
public class DoctorScheduleController {

    @Autowired
    private DoctorScheduleService doctorScheduleService;

    @PostMapping("/add")
    public Result<DoctorSchedule> addSchedule(@RequestBody DoctorSchedule doctorSchedule) {
        return Result.success(doctorScheduleService.addSchedule(doctorSchedule));
    }

    @PostMapping("/update")
    public Result<DoctorSchedule> updateSchedule(@RequestBody DoctorSchedule doctorSchedule) {
        return Result.success(doctorScheduleService.updateSchedule(doctorSchedule));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteSchedule(@PathVariable Long id) {
        return Result.success(doctorScheduleService.deleteSchedule(id));
    }

    @GetMapping("/get/{id}")
    public Result<DoctorSchedule> getScheduleById(@PathVariable Long id) {
        return Result.success(doctorScheduleService.getScheduleById(id));
    }

    @GetMapping("/listByDoctor/{doctorId}")
    public Result<List<DoctorSchedule>> getSchedulesByDoctorId(@PathVariable Long doctorId) {
        return Result.success(doctorScheduleService.getSchedulesByDoctorId(doctorId));
    }

    @GetMapping("/listByDate/{date}")
    public Result<List<DoctorSchedule>> getSchedulesByDate(@PathVariable String date) {
        return Result.success(doctorScheduleService.getSchedulesByDate(date));
    }

    @GetMapping("/list")
    public Result<List<DoctorSchedule>> getAllSchedules() {
        return Result.success(doctorScheduleService.getAllSchedules());
    }
}