package edu.iker.prestamobiblioteca.model.dto;

import java.time.LocalDate;

public record PrestamoRequestDTO(Long usuarioId,Long libroId,LocalDate fecha,Integer dias) {
    
}
