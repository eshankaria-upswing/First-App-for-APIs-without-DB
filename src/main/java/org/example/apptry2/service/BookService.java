package org.example.apptry2.service;

import org.example.apptry2.model.Book;
import org.example.apptry2.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(Book book) {
        return bookRepository.update(book);
    }

    public boolean deleteBook(Long id) {
        return bookRepository.delete(id);
    }

    public Optional<Book> borrowBook(Long id) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            if (book.isAvailable()) {
                book.setAvailable(false);
                bookRepository.update(book);
                return Optional.of(book);
            }
            return Optional.empty();
        }
        return Optional.empty();
    }

    public Optional<Book> returnBook(Long id) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            if (!book.isAvailable()) {
                book.setAvailable(true);
                bookRepository.update(book);
                return Optional.of(book);
            }
            return Optional.of(book);
        }
        return Optional.empty();
    }
}
