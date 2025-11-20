package com.example.library.dto;

public class BookResponse {
    private Long id;
    private String title;
    private Long authorId;
    private String authorName;

    public BookResponse(Long id, String title, Long authorId, String authorName) {
        this.id = id;
        this.title = title;
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }
}