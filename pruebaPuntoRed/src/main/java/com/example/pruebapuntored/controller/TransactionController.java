package com.example.pruebapuntored.controller;

import com.example.pruebapuntored.model.Transaction;
import com.example.pruebapuntored.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "http://localhost:5173/transactions")
public class TransactionController {

    private final TransactionRepository transactionRepository;

    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // Crear una transacción
    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Obtener todas las transacciones
    @GetMapping
    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    // Obtener una transacción por ID
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }

}
