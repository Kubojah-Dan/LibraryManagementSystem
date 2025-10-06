package com.example.library.repository;

import com.example.library.model.Book;
import java.util.Collection;
import java.util.Optional;

public interface BookRepository {
    Book save(Book book);

    Optional<Book> findById(String id);

    Collection<Book> findAll();

    boolean delete(String id);
}
