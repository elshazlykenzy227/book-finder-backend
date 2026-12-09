
package com.example.book_finder_backend.service;

import com.example.book_finder_backend.dto.OpenLibraryBook;
import com.example.book_finder_backend.dto.OpenLibrarySearchResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OpenLibraryService {

    private final RestClient restClient;

    public OpenLibraryService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://openlibrary.org")
                .build();
    }

    public List<OpenLibraryBook> searchByTitle(String title) {

        OpenLibrarySearchResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search.json")
                        .queryParam("title", "{title}")
                        .queryParam("fields", "key,title,author_name")
                        .queryParam("limit", 3)
                        .build(title))
                .retrieve()
                .body(OpenLibrarySearchResponse.class);

        if (response == null || response.docs() == null) {
            return List.of();
        }

        return response.docs();
    }
}
