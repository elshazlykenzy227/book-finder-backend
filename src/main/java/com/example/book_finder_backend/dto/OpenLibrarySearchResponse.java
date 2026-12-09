
package com.example.book_finder_backend.dto;

import java.util.List;

public record OpenLibrarySearchResponse(
        List<OpenLibraryBook> docs
) {}
