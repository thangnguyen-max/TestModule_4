package com.example.testmodule_4.Service;

import com.example.testmodule_4.Domain.Transaction;
import com.example.testmodule_4.Repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Transaction> getTransactions() {
        return this.transactionRepository.findAll();
    }

    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public Transaction getTransactionById(long id) {
        return transactionRepository.findById(id);
    }

    public void deleteTransaction(long id) {
        transactionRepository.deleteById(id);
    }
}
