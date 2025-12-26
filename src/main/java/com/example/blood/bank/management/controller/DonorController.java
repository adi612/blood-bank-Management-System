package com.example.blood.bank.management.controller;

import com.example.blood.bank.management.model.Donor;
import com.example.blood.bank.management.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {
    @Autowired
    private DonorService donorService;

    @PostMapping("/add")
    public Donor addDonor(@RequestBody Donor donor) {
        return donorService.saveDonor(donor);
    }

    @GetMapping
    public List<Donor> getAllDonors() {
        return donorService.getAllDonors();
    }

    @GetMapping("/group/{bloodGroup}")
    public List<Donor> getByGroup(@PathVariable String bloodGroup) {
        return donorService.getByBloodGroup(bloodGroup);
    }
}

