package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.model.Transaction;

import java.util.Collection;

public interface LibraryService {
    Book addBook(Book book);

    boolean removeBook(String bookId, int copies);

    Member registerMember(Member member);

    boolean borrowBook(String memberId, String bookId);

    boolean returnBook(String memberId, String bookId);

    Collection<Book> viewAllBooks();

    Collection<Book> viewBorrowedBooks(String memberId);

    Collection<Transaction> viewTransactions();
}
