package com.uptc.taller_bases_2.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "editorial")
public class Editorial {
	@Id
    @Column(name = "id_editorial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id_editorial")
    @SequenceGenerator(name = "seq_id_editorial", sequenceName = "seq_id_editorial", allocationSize = 1)
    private Long idEditorial;

    @Column(name = "nombre", nullable = false, length=100)
    private String nombre;

    @Column(name = "pais", length=50)
    private String pais;

    @OneToMany(mappedBy = "editorial")
    private List<Libro> libros;

    public Editorial() {
    }
    public Editorial(Long idEditorial, String nombre, String pais) {
        this.idEditorial = idEditorial;
        this.nombre = nombre;
        this.pais = pais;
    }

    public Long getIdEditorial() {
        return idEditorial; 
    }   
    public void setEditorial(Long idEditorial) {
        this.idEditorial = idEditorial;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public List<Libro> getLibro(){
        return libros;
    }
    public void setLibro(List<Libro> libros){
        this.libros = libros;
    }

    @Override
    public String toString() {
        return "Editorial [idEditorial=" + idEditorial + ", nombre=" + nombre + ", pais=" + pais + "]";
    }
}
