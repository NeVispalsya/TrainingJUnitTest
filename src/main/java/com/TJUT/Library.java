package com.TJUT;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Library {
        private List<Book> books = new ArrayList<>();

        public void addBook(Book book){
                if (book==null){
                        throw new IllegalArgumentException("Нужно передать книгу");
                }else if (book.getAuthor()==null||book.getTittle()==null) {
                        throw new IllegalArgumentException("Нужно чтобы в книге было название и автор");
                } else if (books.contains(book)) {
                        throw  new IllegalArgumentException("Такая книга уже есть в нашей библиотеке");
                }
                books.add(book);
        }

        public boolean removeBook(Book book){
                if (book==null){
                        throw new IllegalArgumentException("Нужно передать книгу");
                } else if (book.getAuthor()==null||book.getTittle()==null) {
                        throw new IllegalArgumentException("Нужно чтобы в книге было название и автор");
                }
                return books.remove(book);
        }

        public List<Book> getBooks() {
                if (books.isEmpty()){
                        throw new IllegalStateException("В библиотеке нет книг");
                }
                return books;
        }

        public int getBookCount() {
                return books.size();
        }
}
