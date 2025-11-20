package com.example.library.service;

import com.example.library.dto.BookResponse;
import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    public BookResponse createBook(String title, Long authorId) {
        Author author = authorService.findById(authorId);
        Book book = new Book(title);
        book.setAuthor(author);
        Book saved = bookRepository.save(book);
        return toDto(saved);
    }

    public BookResponse getBook(Long id) {
        return bookRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new com.example.library.exception.NotFoundException("Book not found with id: " + id));
    }

    public List<BookResponse> getBooksByAuthor(Long authorId) {
    // validate author exists
        authorService.findById(authorId);
        return bookRepository.findByAuthorId(authorId).stream().map(this::toDto).collect(Collectors.toList());
    }

    private BookResponse toDto(Book b) {
        Long authorId = b.getAuthor() != null ? b.getAuthor().getId() : null;
        String authorName = b.getAuthor() != null ? b.getAuthor().getName() : null;
        return new BookResponse(b.getId(), b.getTitle(), authorId, authorName);
    }
}