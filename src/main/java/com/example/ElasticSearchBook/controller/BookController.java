package com.example.ElasticSearchBook.controller;

import com.example.ElasticSearchBook.model.command.CreateBookCommand;
import com.example.ElasticSearchBook.model.viewDto.BookSearchView;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {



    @PostMapping
    public BookSearchView addBook(final @RequestBody CreateBookCommand book) {
        return null;
    }

}
