package com.re.bt01.service;

import com.re.bt01.entity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final List<Book> bookList = new ArrayList<>();
    private Long currentId = 1L;

    public List<Book> getAllBooks() {
        return bookList;
    }

    public Optional<Book> getBookById(Long id) {
        return bookList.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    public Book createBook(Book book) {
        book.setId(currentId++);
        bookList.add(book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book newBook) {
        return getBookById(id).map(book -> {
            book.setName(newBook.getName());
            book.setAuthor(newBook.getAuthor());
            book.setPrice(newBook.getPrice());
            return book;
        });
    }

    public boolean deleteBook(Long id) {
        return bookList.removeIf(book -> book.getId().equals(id));
    }
}
