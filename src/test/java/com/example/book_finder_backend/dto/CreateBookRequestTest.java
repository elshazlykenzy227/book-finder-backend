package com.example.book_finder_backend.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreateBookRequestTest {

    private final Validator validator =
            Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void rejectsBlankBookInformation() {
        CreateBookRequest request =
                new CreateBookRequest("  ", "");

        var errors = validator.validate(request);

        assertEquals(2, errors.size());
    }

    @Test
    void acceptsValidBookInformation() {
        CreateBookRequest request =
                new CreateBookRequest("Emma", "Jane Austen");

        var errors = validator.validate(request);

        assertTrue(errors.isEmpty());
    }
}
