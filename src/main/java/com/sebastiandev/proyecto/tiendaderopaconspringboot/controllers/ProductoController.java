package com.sebastiandev.proyecto.tiendaderopaconspringboot.controllers;

import com.sebastiandev.proyecto.tiendaderopaconspringboot.models.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Arrays;
import java.util.List;


@Controller
public class ProductoController {

    @GetMapping("/producto")
    public String producto(Model model) {
        Producto producto = new Producto(5,"Vestido Blanco", 599, "Spring Fashion");

        model.addAttribute("producto", producto);
        return "producto";
    }

    @GetMapping("/productos")
    public String productos(Model model) {
        model.addAttribute("titulo","Lista de productos");

        return "productos";
    }

    @ModelAttribute("productos")
    public List<Producto> usersModel() {

        return Arrays.asList(
                new Producto(5,"Vestido Blanco", 599, "Spring Fashion"),
                new Producto(2,"Playera Blanca", 249, "Spring Fashion"),
                new Producto(3,"Falda Roja", 299, "Spring Fashion"),
                new Producto(4,"Jeans Oversize", 999, "Spring Fashion")
        );
    }
}
