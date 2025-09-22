package com.uptc.taller_bases_2.controllers;

import com.uptc.taller_bases_2.models.Ejemplar;
import com.uptc.taller_bases_2.services.EjemplarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/ejemplar")
public class EjemplarController {
    @Autowired
    private EjemplarService ejemplarService;
    @GetMapping("/findAll")
    public List<Ejemplar> findAll() {
        return ejemplarService.findAll();
    }
    @GetMapping("/findById/{id}")
    public Ejemplar getEjemplarById(@PathVariable Long id) {
        return ejemplarService.findById(id);
    }
    @PostMapping("/save")
    public Ejemplar createEjemplar(@RequestBody Ejemplar ejemplar) {
        return ejemplarService.save(ejemplar);
    }
    @PutMapping("/update/{id}")
    public Ejemplar updateEjemplar(@PathVariable Long id, @RequestBody Ejemplar ejemplar) {
        Ejemplar entity = ejemplarService.update(id, ejemplar);
        return entity;
    }
    @DeleteMapping("/delete/{id}")
    public Ejemplar deleteEjemplar(@PathVariable Long id) {
        Ejemplar entity = ejemplarService.delete(id);
        return entity;
    }
}