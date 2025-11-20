package com.example.pruebapuntored.repository;

import com.example.pruebapuntored.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
