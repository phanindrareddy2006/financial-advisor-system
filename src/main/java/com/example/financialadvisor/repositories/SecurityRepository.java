package com.example.financialadvisor.repositories;

import com.example.financialadvisor.entities.Security;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SecurityRepository extends JpaRepository<Security, Long> {
}