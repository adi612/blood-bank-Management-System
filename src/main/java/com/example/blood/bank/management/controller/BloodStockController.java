package com.example.blood.bank.management.controller;

import com.example.blood.bank.management.model.BloodStock;
import com.example.blood.bank.management.service.BloodStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bloodstock")
public class BloodStockController {

    @Autowired
    private BloodStockService bloodStockService;

    // ➕ Add new stock
    @PostMapping("/add")
    public BloodStock addStock(@RequestBody BloodStock stock) {
        return bloodStockService.addOrUpdateStock(stock);
    }

    // Get all blood stock
    @GetMapping("/get")
    public List<BloodStock> getAllStocks() {
        return bloodStockService.getAllStocks();
    }

    // Get specific blood group stock
    @GetMapping("/get/{group}")
    public BloodStock getStockByGroup(@PathVariable String group) {
        return bloodStockService.getStockByGroup(group);
    }

    // Update units for a specific blood group
    @PutMapping("/update/{group}")
    public String updateUnits(@PathVariable String group, @RequestParam int units) {
        bloodStockService.updateUnits(group, units);
        return "Units updated successfully for group: " + group;
    }

    // Delete stock for a blood group
    @DeleteMapping("/delete/{group}")
    public String deleteStock(@PathVariable String group) {
        bloodStockService.deleteStock(group);
        return "Deleted blood stock for group: " + group;
    }
}
