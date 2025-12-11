package org.example.library.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.library.model.Book;
import org.example.library.service.BookService;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Book Management")
public class BookController {

    private final BookService bookService;

    @Operation(summary = "Получить все книги")
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PageRequest pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(bookService.getAllBooks(pageable));
    }

    @PostMapping("/{id}/borrow")
    public ResponseEntity<?> borrowBook(
            @Parameter(description = "ID книги") @PathVariable UUID id,
            @RequestParam UUID userId
    ) {
        try {
            return ResponseEntity.ok(bookService.borrowBook(id, userId));
        } catch (BookNotAvailableException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
