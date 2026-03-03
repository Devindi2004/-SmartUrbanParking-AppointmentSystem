package org.example.smarturbanparking.repository;

import org.example.smarturbanparking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}