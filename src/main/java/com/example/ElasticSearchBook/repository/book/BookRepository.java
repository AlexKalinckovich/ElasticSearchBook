package com.example.ElasticSearchBook.repository.book;

import com.example.ElasticSearchBook.model.entity.Book;
import com.example.ElasticSearchBook.repository.ReadRepository;
import com.example.ElasticSearchBook.repository.WriteRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface BookRepository extends
        ReactiveSortingRepository<Book, Long>,
        ReadRepository<Book, Long>,
        WriteRepository<Book, Long> {

    Mono<Book> findByIsbn(String isbn);
}
