package com.uptc.taller_bases_2.controllers;
import com.uptc.taller_bases_2.models.Editorial;
import com.uptc.taller_bases_2.services.EditorialService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/editorial")
public class EditorialController {
    @Autowired
    private EditorialService editorialService;

    @GetMapping("/findAll")
    public List<Editorial> findAll() {
        return editorialService.findAll();
    }

    @GetMapping("/findById/{id}")
    public Editorial getEditorialById(@PathVariable Long id) {
        return editorialService.findById(id);
    }

    @PostMapping("/save")
    public Editorial createEditorial(@RequestBody Editorial editorial) {
        return editorialService.save(editorial);
    }

    @PutMapping("/update/{id}")
    public Editorial updateEditorial(@PathVariable Long id, @RequestBody Editorial editorial) {
        Editorial entity = editorialService.update(id, editorial);
        return entity;
    }
    @DeleteMapping("/delete/{id}")
    public Editorial deleteEditorial(@PathVariable Long id) {
        Editorial entity = editorialService.delete(id);
        return entity;
    }
}
