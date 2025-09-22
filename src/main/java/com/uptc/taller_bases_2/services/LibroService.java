package com.uptc.taller_bases_2.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uptc.taller_bases_2.models.Libro;
import com.uptc.taller_bases_2.repositories.LibroRepository;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }
    public Libro findById(Long id) {
        return libroRepository.findById(id).orElseThrow();
    }
    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }
    public Libro delete(Long id) {
        Libro libro = findById(id);
        libroRepository.delete(libro);
        return libro;
    }
    public Libro update(Long id, Libro libro) {
        Libro libroToUpdate = findById(id);
        libroToUpdate.setTitulo(libro.getTitulo());
        libroToUpdate.setAnioPublicacion(libro.getAnioPublicacion());
        libroToUpdate.setEditorial(libro.getEditorial());
        return libroRepository.save(libroToUpdate);
    }
}
