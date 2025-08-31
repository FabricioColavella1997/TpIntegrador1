package com.bbva.clase07.controller;

import com.bbva.clase07.adapters.mongo.ProductoDocument;
import com.bbva.clase07.adapters.mongo.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping
    public List<ProductoDocument> listarTodos() {
        return productoRepository.findAll();
    }

    @PostMapping
    public ProductoDocument crearProducto(@RequestBody ProductoDocument producto) {
        return productoRepository.save(producto);
    }

    @GetMapping("/{id}")
    public Optional<ProductoDocument> buscarPorId(@PathVariable String id) {
        return productoRepository.findById(id);
    }
}
