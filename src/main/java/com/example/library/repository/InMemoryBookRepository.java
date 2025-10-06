package com.example.library.repository;

import com.example.library.model.Book;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> store = new ConcurrentHashMap<>();

    @Override
    public Book save(Book book) {
        store.put(book.getId(), book);
        return book;
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Collection<Book> findAll() {
        return Collections.unmodifiableCollection(store.values());
    }

    @Override
    public boolean delete(String id) {
        return store.remove(id) != null;
    }
}
