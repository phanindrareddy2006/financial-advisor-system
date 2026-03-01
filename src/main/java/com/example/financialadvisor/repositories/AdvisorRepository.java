package com.example.financialadvisor.repositories;

import com.example.financialadvisor.entities.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdvisorRepository extends JpaRepository<Advisor, Long> {
}