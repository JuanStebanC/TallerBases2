package com.uptc.taller_bases_2.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "ejemplar")
public class Ejemplar {
	@Id
    @Column(name = "id_ejemplar")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_id_ejemplar")
    @SequenceGenerator(name = "seq_id_ejemplar", sequenceName = "seq_id_ejemplar", allocationSize = 1)
    private Long idEjemplar;

    @Column(name = "codigo_barra", nullable = false, length=30)
    private String codigoBarra;

    @Column(name = "estado", length=20)
    private String estado;

    @ManyToOne
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro libro;

    public Ejemplar() {
    }
    public Ejemplar(Long idEjemplar, String codigoBarra, String estado, Libro libro) {
        this.idEjemplar = idEjemplar;
        this.codigoBarra = codigoBarra;
        this.estado = estado;
        this.libro = libro;
    }

    public Long getIdEjemplar() {
        return idEjemplar; 
    }   
    public void setIdEjemplar(Long idEjemplar) {
        this.idEjemplar = idEjemplar;
    }
    public String getCodigoBarra() {
        return codigoBarra;
    }
    public void setCodigoBarra(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Libro getLibro() {
        return libro;
    }
    public void setLibro(Libro libro) {
        this.libro = libro;
    }
    @Override
    public String toString() {
        return "Ejemplar [idEjemplar=" + idEjemplar + ", codigoBarra=" + codigoBarra + ", estado=" + estado + ", idLibro=" + libro + "]"; 
    }
}
