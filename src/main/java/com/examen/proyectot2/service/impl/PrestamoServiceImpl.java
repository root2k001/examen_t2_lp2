package com.examen.proyectot2.service.impl;

import com.examen.proyectot2.model.Prestamo;
import com.examen.proyectot2.repository.PrestamoRepository;
import com.examen.proyectot2.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrestamoServiceImpl implements PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Override
    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }
}
