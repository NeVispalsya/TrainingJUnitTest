package com.TJUT;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Java Guide", "Alexander");
        Library library = new Library();
        library.addBook(book);
        System.out.println(library.getBooks());
        System.out.println(library.getBookCount());
        Book book1 = new Book("Java Guide", "Nikita");
        library.addBook(book1);
        System.out.println(library.getBookCount());
    }
}