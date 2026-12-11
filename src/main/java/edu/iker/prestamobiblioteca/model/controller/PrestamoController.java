package edu.iker.prestamobiblioteca.model.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping ("/api/prestamos")

public class PrestamoController {
    
    @GetMapping
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
    
}
