package com.example.library.repository;

import com.example.library.model.Transaction;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class InMemoryTransactionRepository implements TransactionRepository {
    private final Queue<Transaction> store = new ConcurrentLinkedQueue<>();

    @Override
    public Transaction save(Transaction t) {
        store.add(t);
        return t;
    }

    @Override
    public Collection<Transaction> findAll() {
        return Collections.unmodifiableCollection(new ArrayList<>(store));
    }
}
