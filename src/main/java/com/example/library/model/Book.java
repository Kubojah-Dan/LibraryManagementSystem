package com.example.library.model;

import java.util.Objects;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, int copies) {
        this.id = Objects.requireNonNull(id);
        this.title = Objects.requireNonNull(title);
        this.author = Objects.requireNonNull(author);
        if (copies < 0)
            throw new IllegalArgumentException("copies must be >= 0");
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public synchronized boolean borrowOne() {
        if (availableCopies <= 0)
            return false;
        availableCopies--;
        return true;
    }

    public synchronized void returnOne() {
        if (availableCopies < totalCopies)
            availableCopies++;
    }

    public synchronized void addCopies(int n) {
        if (n <= 0)
            throw new IllegalArgumentException("n must be > 0");
        totalCopies += n;
        availableCopies += n;
    }

    public synchronized boolean removeCopies(int n) {
        if (n <= 0)
            throw new IllegalArgumentException("n must be > 0");
        if (n > availableCopies)
            return false; // can't remove borrowed copies
        totalCopies -= n;
        availableCopies -= n;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Book[%s] %s by %s (available %d/%d)", id, title, author, availableCopies, totalCopies);
    }
}
