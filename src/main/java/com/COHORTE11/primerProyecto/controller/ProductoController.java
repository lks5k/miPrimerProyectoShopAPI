package com.COHORTE11.primerProyecto.controller;

import com.COHORTE11.primerProyecto.model.Producto;
import com.COHORTE11.primerProyecto.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService service;

    @Autowired
    public ProductoController(
            ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> todos() {
        return service.findAll();
    }
}