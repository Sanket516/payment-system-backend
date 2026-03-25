package com.sanket.paymentsystem.repository;

import com.sanket.paymentsystem.model.Transaction;
import com.sanket.paymentsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    Optional<Transaction> findByIdempotencyKey(String key);
    List<Transaction> findBySender(User sender);
}