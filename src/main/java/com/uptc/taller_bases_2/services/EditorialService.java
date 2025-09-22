package com.uptc.taller_bases_2.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uptc.taller_bases_2.models.Editorial;
import com.uptc.taller_bases_2.repositories.EditorialRepository;

@Service
public class EditorialService {
    @Autowired
    private EditorialRepository editorialRepository;

    public List<Editorial> findAll() {
        return editorialRepository.findAll();
    }
    public Editorial findById(Long id) {
        return editorialRepository.findById(id).orElseThrow();
    }
    public Editorial save(Editorial editorial) {
        return editorialRepository.save(editorial);
    }
    public Editorial delete(Long id) {
        Editorial editorial = findById(id);
        editorialRepository.delete(editorial);
        return editorial;
    }
    public Editorial update(Long id, Editorial editorial) {
        Editorial editorialToUpdate = findById(id);
        editorialToUpdate.setNombre(editorial.getNombre());
        editorialToUpdate.setPais(editorial.getPais());
        return editorialRepository.save(editorialToUpdate);
    }
}
