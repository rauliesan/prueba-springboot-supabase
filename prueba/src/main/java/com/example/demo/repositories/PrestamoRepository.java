package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Prestamo;

public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

}
