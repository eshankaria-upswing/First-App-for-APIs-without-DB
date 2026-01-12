package org.example.apptry2.repository;

import org.example.apptry2.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {

    private final Map<Long, Book> books = new HashMap<>();
    private long nextId = 1;

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book save(Book book) {
        book.setId(nextId++);
        books.put(book.getId(), book);
        return book;
    }

    public Optional<Book> update(Book book) {
        if (books.containsKey(book.getId())) {
            books.put(book.getId(), book);
            return Optional.of(book);
        }
        return Optional.empty(); // book not found
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    public boolean existsById(Long id) {
        return books.containsKey(id);
    }
}

