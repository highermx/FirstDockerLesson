package org.example.library.service;

import org.example.library.model.Book;
import org.hibernate.validator.constraints.UUID;

public interface BookService {
    Book createBook(BookDTO bookDTO);
    Book borrowBook(UUID bookId, UUID userId) throws BookNotAvailableException;
}

