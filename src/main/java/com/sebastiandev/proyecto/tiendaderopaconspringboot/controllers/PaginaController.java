package com.sebastiandev.proyecto.tiendaderopaconspringboot.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginaController {
    @GetMapping("/index.html")
    public String inicio() {
        return "index";
    }

    @GetMapping("/productos.html")
    public String productos() {
        return "productos";
    }

    @GetMapping("/nosotros.html")
    public String nosotros() {
        return "nosotros";
    }
}
