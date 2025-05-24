package io.github.paulpope.temulang.books.repositories;

import io.github.paulpope.temulang.books.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepository extends JpaRepository<Book,Long> {

}
