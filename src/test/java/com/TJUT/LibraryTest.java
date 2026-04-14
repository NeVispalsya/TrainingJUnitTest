package com.TJUT;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    private Library library;

    @BeforeEach
    void setUp() {
        library = new Library();
    }
    @Test
    void addBook() throws Exception {
        Book book = new Book("Java Guide", "Alexander");
        library.addBook(book);
        assertNotNull(library.getBooks());
        assertEquals(1,library.getBookCount());
    }

    @Test
    void removeBook(){
        Book book = new Book("Java Guide", "Alexander");
        library.addBook(book);
        library.removeBook(book);
        assertEquals(0,library.getBookCount());
    }

    @Test
    void getBooks(){
        Book book = new Book("Java Guide", "Alexander");
        Book book1 = new Book("Java Guide", "Nikita");
        Book book2 = new Book("Java Guide", "Michael");
        library.addBook(book);
        library.addBook(book1);
        library.addBook(book2);
        assertNotNull(library.getBooks());
        assertEquals(3,library.getBookCount());
    }

    @Test
    void getBookCount(){
        Book book = new Book("Java Guide", "Alexander");
        Book book1 = new Book("Java Guide", "Nikita");
        Book book2 = new Book("Java Guide", "Michael");
        library.addBook(book);
        library.addBook(book1);
        library.addBook(book2);
        assertNotNull(library.getBooks());
        assertEquals(3,library.getBookCount());
    }
    @Test
    void shouldThrowExceptionWhenBookIsNull(){
        Book book = new Book();
        assertThrows(IllegalArgumentException.class, () -> {
            library.addBook(book);
        });
    }
    @Test
    void shouldThrowExceptionWhenLibraryIsEmpty(){
        assertThrows(IllegalStateException.class, () -> {
            library.getBooks();
        });
    }
    @Test
    void shouldThrowExceptionWhenDublicat(){
        Book book = new Book("Java Guide", "Alexander");
        library.addBook(book);
        assertThrows(IllegalArgumentException.class, () -> {
            library.addBook(book);
        });
    }
}