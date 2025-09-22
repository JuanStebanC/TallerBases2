package com.uptc.taller_bases_2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uptc.taller_bases_2.models.Editorial;

@Repository
public interface EditorialRepository extends JpaRepository<Editorial, Long>{
    
}
