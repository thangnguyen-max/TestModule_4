package com.example.testmodule_4.Repository;

import com.example.testmodule_4.Domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    Transaction save(Transaction transaction);

    List<Transaction> findAll();

    Transaction findById(long id);

    void deleteById(Long id);
}
