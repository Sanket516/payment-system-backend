package com.sanket.paymentsystem.repository;

import com.sanket.paymentsystem.model.Wallet;
import com.sanket.paymentsystem.model.User;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Wallet> findByUser(User user);
}
