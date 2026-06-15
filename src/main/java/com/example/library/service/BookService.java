package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        log.debug("Fetching all books");
        List<Book> books = bookRepository.findAll();
        log.info("Found {} books", books.size());
        return books;
    }

    public Book getBookById(Long id) {
        log.debug("Fetching book with id: {}", id);
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new BookNotFoundException(id));
            log.info("Found book: {}", book);
            return book;
        } catch (BookNotFoundException ex) {
            log.error("Book not found with id: {}", id);
            throw ex;
        }
    }

    public Book createBook(Book book) {
        log.debug("Creating new book: title={}, author={}", book.getTitle(), book.getAuthor());
        Book savedBook = bookRepository.save(book);
        log.info("Book created successfully with id: {}", savedBook.getId());
        return savedBook;
    }

    public Book updateBook(Long id, Book book) {
        log.debug("Updating book with id: {}", id);
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setCategory(book.getCategory());
        existing.setQuantity(book.getQuantity());
        Book updatedBook = bookRepository.save(existing);
        log.info("Book updated successfully with id: {}", updatedBook.getId());
        return updatedBook;
    }

    public Book patchBook(Long id, Book book) {
        log.debug("Patching book with id: {}", id);
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        if (book.getTitle() != null) existing.setTitle(book.getTitle());
        if (book.getAuthor() != null) existing.setAuthor(book.getAuthor());
        if (book.getCategory() != null) existing.setCategory(book.getCategory());
        if (book.getQuantity() != null) existing.setQuantity(book.getQuantity());
        Book patchedBook = bookRepository.save(existing);
        log.info("Book patched successfully with id: {}", patchedBook.getId());
        return patchedBook;
    }

    public void deleteBook(Long id) {
        log.debug("Deleting book with id: {}", id);
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        bookRepository.delete(existing);
        log.info("Book deleted successfully with id: {}", id);
    }
}
