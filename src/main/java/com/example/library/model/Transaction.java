package com.example.library.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Transaction {
    private final String id;
    private final TransactionType type;
    private final String bookId; // may be null for some operations
    private final String memberId; // may be null for some operations
    private final Instant timestamp;

    public Transaction(TransactionType type, String bookId, String memberId) {
        this.id = UUID.randomUUID().toString();
        this.type = Objects.requireNonNull(type);
        this.bookId = bookId;
        this.memberId = memberId;
        this.timestamp = Instant.now();
    }

    public String getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("Transaction[%s] %s book=%s member=%s at %s", id, type, bookId, memberId, timestamp);
    }
}
