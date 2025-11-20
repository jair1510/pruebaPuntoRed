package com.example.pruebapuntored.controller;

import com.example.pruebapuntored.client.PuntoredClient;
import com.example.pruebapuntored.dto.SupplierDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/suppliers")
@CrossOrigin(origins = "http://localhost:5173")
class SupplierController {

    private final PuntoredClient puntoredClient;

    @Autowired
    public SupplierController(PuntoredClient puntoredClient) {
        this.puntoredClient = puntoredClient;
    }

    @GetMapping
    public List <SupplierDto> getSuppliers() {
        return puntoredClient.getSuppliers();
    }
}
