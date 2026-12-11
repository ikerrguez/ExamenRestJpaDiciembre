package edu.iker.prestamobiblioteca.model.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;
import edu.iker.prestamobiblioteca.model.service.IPrestamoService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping ("/api/prestamos")

public class PrestamoController {

    @Autowired
    private IPrestamoService prestamoService;
    
    @GetMapping
    public ResponseEntity<List<Prestamo>> listarPrestamos() {
        return ResponseEntity.ok(prestamoService.listarPrestamos());
    }
    
    
}
