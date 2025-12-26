package com.example.blood.bank.management.repository;

import com.example.blood.bank.management.model.BloodStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BloodStockRepository extends JpaRepository<BloodStock, String> {}

