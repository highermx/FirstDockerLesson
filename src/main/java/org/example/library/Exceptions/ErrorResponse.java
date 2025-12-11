package org.example.library.Exceptions;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String message,
        String path
) {
    public ErrorResponse(String message) {
        this(LocalDateTime.now(), message, "");
    }
}
