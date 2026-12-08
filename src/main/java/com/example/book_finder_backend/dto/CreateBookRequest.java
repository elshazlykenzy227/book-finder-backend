package com.example.book_finder_backend.dto;

public record CreateBookRequest(
        String title,
        String author
) {}
