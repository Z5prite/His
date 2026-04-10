package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.Medicine;
import com.neutech.his.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicine")
@CrossOrigin
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @PostMapping("/add")
    public Result<Medicine> addMedicine(@RequestBody Medicine medicine) {
        return Result.success(medicineService.addMedicine(medicine));
    }

    @PostMapping("/update")
    public Result<Medicine> updateMedicine(@RequestBody Medicine medicine) {
        return Result.success(medicineService.updateMedicine(medicine));
    }

    @DeleteMapping("/delete/{id}")
    public Result<Boolean> deleteMedicine(@PathVariable Long id) {
        return Result.success(medicineService.deleteMedicine(id));
    }

    @GetMapping("/get/{id}")
    public Result<Medicine> getMedicineById(@PathVariable Long id) {
        return Result.success(medicineService.getMedicineById(id));
    }

    @GetMapping("/list")
    public Result<List<Medicine>> getAllMedicines() {
        return Result.success(medicineService.getAllMedicines());
    }

    @PostMapping("/updateStock")
    public Result<Boolean> updateStock(@RequestParam Long id, @RequestParam Integer quantity) {
        return Result.success(medicineService.updateStock(id, quantity));
    }
}