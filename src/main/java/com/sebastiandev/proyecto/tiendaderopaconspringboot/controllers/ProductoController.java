package com.sebastiandev.proyecto.tiendaderopaconspringboot.controllers;

import com.sebastiandev.proyecto.tiendaderopaconspringboot.models.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ProductoController {

    @GetMapping("/producto")
    public String producto(Model model) {
        Producto producto = new Producto(5,"Vestido Blanco", 599, "Spring Fashion");

        model.addAttribute("producto", producto);
        return "producto";
    }
}
