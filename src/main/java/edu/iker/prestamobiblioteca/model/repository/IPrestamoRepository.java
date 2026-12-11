package edu.iker.prestamobiblioteca.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;

public interface IPrestamoRepository extends JpaRepository <Prestamo, Long>{
    
}
