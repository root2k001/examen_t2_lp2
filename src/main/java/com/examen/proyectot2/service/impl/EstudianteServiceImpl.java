package com.examen.proyectot2.service.impl;

import com.examen.proyectot2.model.Estudiante;
import com.examen.proyectot2.repository.EstudianteRepository;
import com.examen.proyectot2.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }
}
