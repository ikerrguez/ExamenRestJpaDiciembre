package edu.iker.prestamobiblioteca.model.service.impl;

import java.util.List;
import java.util.Optional;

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
    @Transactional
    public void eliminarPrestamos(Long id) {
        prestamoRepo.deleteById(id);

    }

    @Override
    @Transactional
    public Optional<Prestamo> crearPrestamo() {
        throw new UnsupportedOperationException("Unimplemented method 'crearPrestamo'");
    }

    @Override
    @Transactional
    public Optional<Prestamo> buscarPrestamoPorId(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'buscarPrestamoPorId'");
    }

    @Override
    @Transactional
    public Optional<Prestamo> actualizarPrestamo(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'actualizarPrestamo'");
    }
    
}
