package com.uptc.taller_bases_2.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.uptc.taller_bases_2.models.Libro;
import com.uptc.taller_bases_2.services.LibroService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/libro")
public class LibroController {
    @Autowired
    private LibroService libroService;
    @GetMapping("/findAll")
    public List<Libro> findAll() {
        return libroService.findAll();
    }
    @GetMapping("/findById")
    public Libro getLibroById(@RequestParam Long id) {
        return libroService.findById(id);
    }
    @PostMapping("/save")
    public Libro createLibro(@RequestBody Libro libro) {
        return libroService.save(libro);
    }
    @PutMapping("/update/{id}")
    public Libro updateLibro(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.update(id, libro);
    }
    @DeleteMapping("/delete/{id}")
    public Libro deleteLibro(Long id) {
        Libro entity = libroService.delete(id);
        return entity;
    }
}
