package com.example.financialadvisor.repositories;

import com.example.financialadvisor.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}