package com.example.library.repository;

import com.example.library.model.Transaction;
import java.util.Collection;

public interface TransactionRepository {
    Transaction save(Transaction t);

    Collection<Transaction> findAll();
}
