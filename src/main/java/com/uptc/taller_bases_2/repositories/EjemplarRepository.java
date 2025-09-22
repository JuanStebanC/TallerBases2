package com.uptc.taller_bases_2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uptc.taller_bases_2.models.Ejemplar;

public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {
    
}
