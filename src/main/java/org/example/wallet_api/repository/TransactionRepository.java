package org.example.wallet_api.repository;

import org.example.wallet_api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findAllByWalletIdOrderByCreatedAtDesc(Long walletId);

}
