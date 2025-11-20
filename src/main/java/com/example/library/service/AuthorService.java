package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.exception.NotFoundException;
import com.example.library.repository.AuthorRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found with id: " + id));
    }

    // helper used by tests/demo to create an author
    public Author save(Author a) {
        return authorRepository.save(a);
    }
}
