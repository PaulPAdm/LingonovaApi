package io.github.paulpope.temulang.library.services;

import io.github.paulpope.temulang.library.repositories.BooksRepository;
import io.github.paulpope.temulang.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {
    private final BooksRepository booksRepository;
    private final LessonsRepository lessonsRepository;

    @Autowired
    public LibraryService(BooksRepository booksRepository, LessonsRepository lessonsRepository) {
        this.booksRepository = booksRepository;
        this.lessonsRepository = lessonsRepository;
    }

    



}
