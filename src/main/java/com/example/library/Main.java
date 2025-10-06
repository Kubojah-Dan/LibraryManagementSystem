package com.example.library;

import com.example.library.model.Book;
import com.example.library.model.Member;
import com.example.library.model.Transaction;
import com.example.library.repository.InMemoryBookRepository;
import com.example.library.repository.InMemoryMemberRepository;
import com.example.library.repository.InMemoryTransactionRepository;
import com.example.library.service.LibraryService;
import com.example.library.service.LibraryServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var bookRepo = new InMemoryBookRepository();
        var memberRepo = new InMemoryMemberRepository();
        var txRepo = new InMemoryTransactionRepository();

        LibraryService library = new LibraryServiceImpl(bookRepo, memberRepo, txRepo);

        Scanner scanner = new Scanner(System.in);
        printHelp();

        boolean running = true;
        while (running) {
            System.out.print("\n> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty())
                continue;
            String[] parts = line.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();
            String arg = parts.length > 1 ? parts[1] : "";

            try {
                switch (cmd) {
                    case "help":
                        printHelp();
                        break;
                    case "add-book": {
                        // format: add-book id;title;author;copies
                        String[] p = arg.split(";", 4);
                        if (p.length < 4) {
                            System.out.println("Usage: add-book id;title;author;copies");
                            break;
                        }
                        Book b = new Book(p[0], p[1], p[2], Integer.parseInt(p[3]));
                        library.addBook(b);
                        System.out.println("Added: " + b);
                        break;
                    }
                    case "remove-book": {
                        // format: remove-book id copies
                        String[] p = arg.split("\\s+");
                        if (p.length < 2) {
                            System.out.println("Usage: remove-book id copies");
                            break;
                        }
                        boolean ok = library.removeBook(p[0], Integer.parseInt(p[1]));
                        System.out.println("Removed copies: " + ok);
                        break;
                    }
                    case "register": {
                        // format: register name
                        if (arg.isEmpty()) {
                            System.out.println("Usage: register name");
                            break;
                        }
                        Member m = new Member(arg);
                        library.registerMember(m);
                        System.out.println("Registered: " + m.getId() + " " + m.getName());
                        break;
                    }
                    case "borrow": {
                        // format: borrow memberId bookId
                        String[] p = arg.split("\\s+");
                        if (p.length < 2) {
                            System.out.println("Usage: borrow memberId bookId");
                            break;
                        }
                        boolean ok = library.borrowBook(p[0], p[1]);
                        System.out.println("Borrow: " + ok);
                        break;
                    }
                    case "return": {
                        // format: return memberId bookId
                        String[] p = arg.split("\\s+");
                        if (p.length < 2) {
                            System.out.println("Usage: return memberId bookId");
                            break;
                        }
                        boolean ok = library.returnBook(p[0], p[1]);
                        System.out.println("Return: " + ok);
                        break;
                    }
                    case "list-books":
                        library.viewAllBooks().forEach(System.out::println);
                        break;
                    case "list-borrowed": {
                        // format: list-borrowed memberId
                        if (arg.isEmpty()) {
                            System.out.println("Usage: list-borrowed memberId");
                            break;
                        }
                        library.viewBorrowedBooks(arg).forEach(System.out::println);
                        break;
                    }
                    case "transactions":
                        for (Transaction t : library.viewTransactions())
                            System.out.println(t);
                        break;
                    case "quit":
                    case "exit":
                        running = false;
                        break;
                    default:
                        System.out.println("Unknown command. Type 'help' for commands.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Goodbye.");
        scanner.close();
    }

    private static void printHelp() {
        System.out.println("Available commands:");
        System.out.println("  help                     - show this help");
        System.out.println("  add-book id;title;author;copies - add a new book");
        System.out.println("  remove-book id copies    - remove copies of a book (can't remove borrowed copies)");
        System.out.println("  register name            - register a new member (generates id)");
        System.out.println("  borrow memberId bookId   - borrow a book");
        System.out.println("  return memberId bookId   - return a book");
        System.out.println("  list-books               - list all books");
        System.out.println("  list-borrowed memberId   - list books borrowed by member");
        System.out.println("  transactions             - show all transactions");
        System.out.println("  quit / exit              - exit the program");
    }
}
