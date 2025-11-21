package com.example.pruebapuntored.controller;

import com.example.pruebapuntored.client.PuntoredClient;
import com.example.pruebapuntored.dto.BuyRequest;
import com.example.pruebapuntored.dto.BuyResponse;
import com.example.pruebapuntored.model.Transaction;
import com.example.pruebapuntored.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "http://localhost:5173")
public class TransactionController {

    private final TransactionRepository transactionRepository;
    private final PuntoredClient puntoredClient;

    @Autowired
    public TransactionController(
            TransactionRepository transactionRepository,
            PuntoredClient puntoredClient
    ) {
        this.transactionRepository = transactionRepository;
        this.puntoredClient = puntoredClient;
    }

    @PostMapping
    public BuyResponse create(@RequestBody BuyRequest request) {

        if (!request.getCellPhone().matches("^3\\d{9}$")) {
            throw new RuntimeException("El número debe iniciar en 3 y tener 10 dígitos.");
        }

        if (request.getValue() < 1000 || request.getValue() > 100000) {
            throw new RuntimeException("El monto debe estar entre 1,000 y 100,000.");
        }

        BuyResponse response = puntoredClient.buy(request);

        Transaction tx = new Transaction();
        tx.setSupplierId(request.getSupplierId());
        tx.setAmount(request.getValue());
        tx.setPhone(request.getCellPhone());
        tx.setTicket(response.getTransactionalID());
        tx.setSuccess(response.isSuccess());

        transactionRepository.save(tx);

        return response;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
}
