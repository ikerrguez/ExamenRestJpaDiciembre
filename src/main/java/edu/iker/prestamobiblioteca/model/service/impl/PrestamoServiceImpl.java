package edu.iker.prestamobiblioteca.model.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.iker.prestamobiblioteca.model.entitys.Prestamo;
import edu.iker.prestamobiblioteca.model.repository.PrestamoRepository;
import edu.iker.prestamobiblioteca.model.service.IPrestamoService;

@Service
public class PrestamoServiceImpl implements IPrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepo;

    @Override
    @Transactional(readOnly = true)
    public List<Prestamo> listarPrestamos() {
        List<Prestamo> prestamos = prestamoRepo.findAll();
        
        
        for (Prestamo p: prestamos){




        }

        return null;


    }

    @Override
    public void eliminarPrestamos(Long id) {
        prestamoRepo.deleteById(id);
    }
    
}
