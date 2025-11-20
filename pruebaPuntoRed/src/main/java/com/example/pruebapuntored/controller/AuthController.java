package com.example.pruebapuntored.controller;

import com.example.pruebapuntored.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.pruebapuntored.repository.UserRepository;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:5173")
class AuthController {
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        System.out.println(user);
        return userRepository.findByEmail(user.getEmail())
                .map(u -> {
                    if (u.getPassword().equals(user.getPassword())) {
                        return ResponseEntity.ok("Login exitoso: token-simulado");
                    } else {
                        return ResponseEntity.status(401).body("Contraseña incorrecta");
                    }
                })
                .orElse(ResponseEntity.status(401).body("Usuario no encontrado"));
    }

}
