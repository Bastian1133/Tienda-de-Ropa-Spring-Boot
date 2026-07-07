package com.sebastiandev.proyecto.tiendaderopaconspringboot.controllers;

import com.sebastiandev.proyecto.tiendaderopaconspringboot.models.Producto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ProductoRestController {

    @GetMapping("/producto")
    public Producto producto() {

        return new Producto(1,"Playera Oversize Negra", 399, "Spring Fashion");
    }

    @GetMapping("/productos")
    public List<Producto> productos() {
        Producto producto = new Producto(1,"Playera Oversize Negra", 399, "Spring Fashion");
        Producto producto2 = new Producto(2,"Playera Blanca", 249, "Spring Fashion");
        Producto producto3 = new Producto(3,"Falda Roja", 299, "Spring Fashion");
        Producto producto4 = new Producto(4,"Jeans Oversize", 999, "Spring Fashion");

        List<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(producto);
        listaProductos.add(producto2);
        listaProductos.add(producto3);
        listaProductos.add(producto4);

        return listaProductos;
    }
}
