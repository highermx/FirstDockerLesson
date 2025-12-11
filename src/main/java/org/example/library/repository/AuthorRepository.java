package org.example.library.repository;

import org.example.library.model.Author;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, UUID> {
    @Query("SELECT a FROM Author a WHERE lower(a.name) LIKE lower(concat('%', :query, '%'))")
    List<Author> searchByName(@Param("query") String query);
}
