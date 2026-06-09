package com.examen.proyectot2.service.impl;

import com.examen.proyectot2.model.Libro;
import com.examen.proyectot2.repository.LibroRepository;
import com.examen.proyectot2.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }
}
