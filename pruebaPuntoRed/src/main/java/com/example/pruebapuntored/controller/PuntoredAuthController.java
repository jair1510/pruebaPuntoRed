package com.example.pruebapuntored.controller;

import com.example.pruebapuntored.client.PuntoredClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/puntored")
@CrossOrigin(origins = "http://localhost:5173")
class PuntoredAuthController {

    @Autowired
    private PuntoredClient puntoredClient;

    @GetMapping("/auth")
    public ResponseEntity<?> getToken() {
        try {
            String token = puntoredClient.authenticate();
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error autenticando con Puntored");
        }
    }

}
