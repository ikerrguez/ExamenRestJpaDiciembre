package edu.iker.prestamobiblioteca.model.service;

import java.util.List;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;

public interface IPrestamoService {
    List<Prestamo> listarPrestamos();

    void eliminarPrestamos(Long id);
    



    
}
