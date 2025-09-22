package com.uptc.taller_bases_2.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uptc.taller_bases_2.models.Ejemplar;
import com.uptc.taller_bases_2.repositories.EjemplarRepository;

@Service
public class EjemplarService {
    @Autowired
    private EjemplarRepository ejemplarRepository;

    public List<Ejemplar> findAll() {
        return ejemplarRepository.findAll();
    }
    public Ejemplar findById(Long id) {
        return ejemplarRepository.findById(id).orElseThrow();
    }
    public Ejemplar save(Ejemplar ejemplar) {
        return ejemplarRepository.save(ejemplar);
    }
    public Ejemplar delete(Long id) {
        Ejemplar ejemplar = findById(id);
        ejemplarRepository.delete(ejemplar);
        return ejemplar;
    }
    public Ejemplar update(Long id, Ejemplar ejemplar) {
        Ejemplar ejemplarToUpdate = findById(id);
        ejemplarToUpdate.setCodigoBarra(ejemplar.getCodigoBarra());
        ejemplarToUpdate.setEstado(ejemplar.getEstado());
        return ejemplarRepository.save(ejemplarToUpdate);
    }
}
