package com.pm.spfproject.services;

import com.pm.spfproject.domain.Book;

import java.util.List;

public interface BookService {
    Iterable<Book> findAll();
}
