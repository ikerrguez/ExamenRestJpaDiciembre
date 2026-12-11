package edu.iker.prestamobiblioteca.model.entitys;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="prestamos")

public class Prestamo {

    @Id
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    private Long id;

    @Column 
    private LocalDate fecha;

    @Column
    private Integer dias;

    @ManyToOne (fetch= FetchType.LAZY)
    @JoinColumn (name="usuario_id")
    private Usuario usuario;

    @ManyToOne (fetch= FetchType.LAZY)
    @JoinColumn (name="libro_id")
    private Libro libro;




}
