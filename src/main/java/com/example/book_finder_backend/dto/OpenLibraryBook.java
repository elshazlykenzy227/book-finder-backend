
package com.example.book_finder_backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record OpenLibraryBook(
        String key,
        String title,
        @JsonProperty("author_name") List<String> authors
) {}
