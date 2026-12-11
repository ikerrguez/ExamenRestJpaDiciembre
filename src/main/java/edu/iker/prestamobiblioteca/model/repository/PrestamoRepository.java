package edu.iker.prestamobiblioteca.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;

public interface PrestamoRepository extends JpaRepository <Prestamo, Long>{
    List<Prestamo> findByUsuarioId(Long usuarioId);
    
}
