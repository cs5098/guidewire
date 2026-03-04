package com.example.lib;

import java.util.*;

public class LibraryApp {
    static class Book {
        final int id;
        String title;
        String author;
        boolean available = true;
        String issuedTo = null;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }

        @Override
        public String toString() {
            return "Book{id=" + id + ", '" + title + "' by " + author +
                    ", available=" + available + (issuedTo != null ? ", issuedTo=" + issuedTo : "") + "}";
        }
    }

    static final Scanner sc = new Scanner(System.in);
    static int bookSeq = 1000;
    static final Map<Integer, Book> catalog = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== LIBRARY SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. List All Books");
            System.out.println("3. Search by Title");
            System.out.println("4. Search by Author");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int ch = safeInt();
            switch (ch) {
                case 1 -> addBook();
                case 2 -> listBooks();
                case 3 -> searchTitle();
                case 4 -> searchAuthor();
                case 5 -> issueBook();
                case 6 -> returnBook();
                case 7 -> { System.out.println("Bye!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addBook() {
        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Author: ");
        String author = sc.nextLine().trim();
        int id = ++bookSeq;
        catalog.put(id, new Book(id, title, author));
        System.out.println("Book added with ID: " + id);
    }

    static void listBooks() {
        if (catalog.isEmpty()) { System.out.println("No books."); return; }
        catalog.values().forEach(System.out::println);
    }

    static void searchTitle() {
        System.out.print("Title keyword: ");
        String q = sc.nextLine().trim().toLowerCase();
        catalog.values().stream()
                .filter(b -> b.title.toLowerCase().contains(q))
                .forEach(System.out::println);
    }

    static void searchAuthor() {
        System.out.print("Author keyword: ");
        String q = sc.nextLine().trim().toLowerCase();
        catalog.values().stream()
                .filter(b -> b.author.toLowerCase().contains(q))
                .forEach(System.out::println);
    }

    static void issueBook() {
        System.out.print("Book ID: ");
        int id = safeInt();
        Book b = catalog.get(id);
        if (b == null) { System.out.println("Not found."); return; }
        if (!b.available) { System.out.println("Already issued."); return; }
        System.out.print("Issue to (member name): ");
        String member = sc.nextLine().trim();
        b.available = false;
        b.issuedTo = member;
        System.out.println("Issued to " + member);
    }

    static void returnBook() {
        System.out.print("Book ID: ");
        int id = safeInt();
        Book b = catalog.get(id);
        if (b == null) { System.out.println("Not found."); return; }
        if (b.available) { System.out.println("Book is already in library."); return; }
        b.available = true;
        b.issuedTo = null;
        System.out.println("Returned. Thank you!");
    }

    static int safeInt() {
        while (true) {
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Enter a number: "); }
        }
    }
}