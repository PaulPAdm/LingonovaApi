package io.github.paulpope.temulang.library.repositories;

import io.github.paulpope.temulang.library.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepository extends JpaRepository<Book,Long> {
    Book findByTitle(String title);
    Book findById(long id);
}
