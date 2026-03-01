package com.example.financialadvisor.repositories;

import com.example.financialadvisor.entities.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
}