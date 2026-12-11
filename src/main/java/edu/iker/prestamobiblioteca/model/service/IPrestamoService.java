package edu.iker.prestamobiblioteca.model.service;

import java.util.List;
import java.util.Optional;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;

public interface IPrestamoService {
    Optional<Prestamo> crearPrestamo();
    List<Prestamo> listarPrestamos();
    Optional<Prestamo> buscarPrestamoPorId (Long id);
    Optional<Prestamo> actualizarPrestamo(Long id);
    void eliminarPrestamos(Long id);
    
    



    
}
