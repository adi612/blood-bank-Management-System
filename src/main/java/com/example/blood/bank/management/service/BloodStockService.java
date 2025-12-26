package com.example.blood.bank.management.service;

import com.example.blood.bank.management.model.BloodStock;
import com.example.blood.bank.management.repository.BloodStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodStockService {

    @Autowired
    private BloodStockRepository bloodStockRepository;

    public BloodStock addOrUpdateStock(BloodStock stock) {
        return bloodStockRepository.save(stock);
    }

    public List<BloodStock> getAllStocks() {
        return bloodStockRepository.findAll();
    }

    public BloodStock getStockByGroup(String bloodGroup) {
        return bloodStockRepository.findById(bloodGroup).orElse(null);
    }

    public void updateUnits(String bloodGroup, int units) {
        BloodStock stock = bloodStockRepository.findById(bloodGroup).orElse(null);
        if (stock != null) {
            stock.setUnitsAvailable(units);
            bloodStockRepository.save(stock);
        }
    }

    public void deleteStock(String bloodGroup) {
        bloodStockRepository.deleteById(bloodGroup);
    }
}
