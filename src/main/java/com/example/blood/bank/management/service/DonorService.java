package com.example.blood.bank.management.service;

import com.example.blood.bank.management.model.Donor;
import com.example.blood.bank.management.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {
    @Autowired
    private DonorRepository donorRepo;

    public Donor saveDonor(Donor donor) {
        return donorRepo.save(donor);
    }

    public List<Donor> getAllDonors() {
        return donorRepo.findAll();
    }

    public List<Donor> getByBloodGroup(String group) {
        return donorRepo.findByBloodGroup(group);
    }
}

