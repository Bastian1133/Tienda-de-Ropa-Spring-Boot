package com.sebastiandev.proyecto.tiendaderopaconspringboot.controllers;

import com.sebastiandev.proyecto.tiendaderopaconspringboot.models.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ProductoRestController {

    @GetMapping("/producto")
    public Producto producto() {

        return new Producto(1L,"Playera Oversize Negra", 399, "Spring Fashion");
    }

    @GetMapping("/productos")
    public List<Producto> productos() {
        Producto producto = new Producto(1L,"Playera Oversize Negra", 399, "Spring Fashion");
        Producto producto2 = new Producto(2L,"Playera Blanca", 249, "Spring Fashion");
        Producto producto3 = new Producto(3L,"Falda Roja", 299, "Spring Fashion");
        Producto producto4 = new Producto(4L,"Jeans Oversize", 999, "Spring Fashion");

        List<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(producto);
        listaProductos.add(producto2);
        listaProductos.add(producto3);
        listaProductos.add(producto4);

        return listaProductos;
    }

    @GetMapping("/productos/{id}")
    public Producto productoId(@PathVariable Long id) {
        Producto producto = new Producto();
        producto.setId(id);
        producto.setMarca("Adidas");
        producto.setPrecio(2299);
        producto.setNombre("Adidas Predator");

        return producto;
    }

    @GetMapping("/productos/buscar")
    public Producto buscar(
            @RequestParam(required = false) String marca,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String talla,
            @RequestParam(required = false) String color) {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setMarca(marca);
        producto.setPrecio(399);
        producto.setNombre("Playera Oversize Negra");
        producto.setCategoria(categoria);
        producto.setTalla(talla);
        producto.setColor(color);

        return producto;
    }

    @PostMapping("/productos/crear")
    public Producto crearProducto(@RequestBody Producto producto) {
        return producto;
    }
}
