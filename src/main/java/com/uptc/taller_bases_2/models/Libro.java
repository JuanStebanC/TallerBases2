package com.uptc.taller_bases_2.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIdentityReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "libro")
public class Libro {
    @Id
    @Column(name = "id_libro")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id_libro")
    @SequenceGenerator(name = "seq_id_libro", sequenceName = "seq_id_libro", allocationSize = 1)
    private Long idLibro;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "anio_publicacion")
    private short anioPublicacion;

    @ManyToOne
    @JoinColumn(name = "id_editorial", nullable = false)
    @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "idEditorial")
    @JsonIdentityReference(alwaysAsId = true)
    private Editorial editorial;

    @OneToMany(mappedBy = "libro")
    private List<Ejemplar> ejemplar;

    public Libro() {
    }

    public Libro(Long idLibro, String titulo, short anioPublicacion, Editorial editorial) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public short getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(short anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }

    public List<Ejemplar> getEjemplar() {
        return ejemplar;
    }

    public void setEjemplar(List<Ejemplar> ejemplar) {
        this.ejemplar = ejemplar;
    }

    @Override
    public String toString() {
        return "Libro [idLibro=" + idLibro + ", titulo=" + titulo + ", anioPublicacion=" + anioPublicacion 
               + ", editorial=" + (editorial != null ? editorial.getNombre() : "null") + "]";
    }
}