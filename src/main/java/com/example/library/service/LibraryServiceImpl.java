package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.model.Transaction;
import com.example.library.model.TransactionType;
import com.example.library.repository.BookRepository;
import com.example.library.repository.MemberRepository;
import com.example.library.repository.TransactionRepository;

import java.util.*;

public class LibraryServiceImpl implements LibraryService {
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final TransactionRepository transactionRepo;

    // track borrowed books per member in memory
    private final Map<String, Set<String>> borrowedByMember = new HashMap<>();

    public LibraryServiceImpl(BookRepository b, MemberRepository m, TransactionRepository t) {
        this.bookRepo = Objects.requireNonNull(b);
        this.memberRepo = Objects.requireNonNull(m);
        this.transactionRepo = Objects.requireNonNull(t);
    }

    @Override
    public Book addBook(Book book) {
        Book saved = bookRepo.save(book);
        transactionRepo.save(new Transaction(TransactionType.ADD_BOOK, book.getId(), null));
        return saved;
    }

    @Override
    public boolean removeBook(String bookId, int copies) {
        Optional<Book> ob = bookRepo.findById(bookId);
        if (ob.isEmpty())
            return false;
        Book book = ob.get();
        boolean ok = book.removeCopies(copies);
        if (ok)
            transactionRepo.save(new Transaction(TransactionType.REMOVE_BOOK, bookId, null));
        return ok;
    }

    @Override
    public Member registerMember(Member member) {
        Member saved = memberRepo.save(member);
        transactionRepo.save(new Transaction(TransactionType.REGISTER_MEMBER, null, saved.getId()));
        return saved;
    }

    @Override
    public boolean borrowBook(String memberId, String bookId) {
        Optional<Member> om = memberRepo.findById(memberId);
        Optional<Book> ob = bookRepo.findById(bookId);
        if (om.isEmpty() || ob.isEmpty())
            return false;
        Book book = ob.get();
        synchronized (book) {
            if (!book.borrowOne())
                return false;
        }
        borrowedByMember.computeIfAbsent(memberId, k -> new HashSet<>()).add(bookId);
        transactionRepo.save(new Transaction(TransactionType.BORROW, bookId, memberId));
        return true;
    }

    @Override
    public boolean returnBook(String memberId, String bookId) {
        Optional<Member> om = memberRepo.findById(memberId);
        Optional<Book> ob = bookRepo.findById(bookId);
        if (om.isEmpty() || ob.isEmpty())
            return false;
        Set<String> set = borrowedByMember.get(memberId);
        if (set == null || !set.remove(bookId))
            return false;
        Book book = ob.get();
        synchronized (book) {
            book.returnOne();
        }
        transactionRepo.save(new Transaction(TransactionType.RETURN, bookId, memberId));
        return true;
    }

    @Override
    public Collection<Book> viewAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Collection<Book> viewBorrowedBooks(String memberId) {
        Set<String> set = borrowedByMember.getOrDefault(memberId, Collections.emptySet());
        List<Book> result = new ArrayList<>();
        for (String bid : set) {
            bookRepo.findById(bid).ifPresent(result::add);
        }
        return result;
    }

    @Override
    public Collection<Transaction> viewTransactions() {
        return transactionRepo.findAll();
    }
}
