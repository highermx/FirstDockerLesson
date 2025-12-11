package org.example.library.DTOandMapper;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.ISBN;
import org.hibernate.validator.constraints.UUID;

public record BookDTO(
        @NotBlank String title,
        @ISBN String isbn,
        @NotNull UUID authorId
) {}
