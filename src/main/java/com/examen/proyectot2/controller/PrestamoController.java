package com.examen.proyectot2.controller;

import com.examen.proyectot2.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping({"/", "/listado"})
    public String listarPrestamos(Model model) {
        model.addAttribute("prestamos", prestamoService.listarTodos());
        return "prestamo/ListadoPrestamo";
    }
}
