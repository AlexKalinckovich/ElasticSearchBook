package com.example.ElasticSearchBook.repository.author;

import com.example.ElasticSearchBook.model.entity.Author;
import com.example.ElasticSearchBook.repository.ReadRepository;
import com.example.ElasticSearchBook.repository.WriteRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends
        ReactiveSortingRepository<Author, Long>,
        ReadRepository<Author, Long>,
        WriteRepository<Author, Long> {

    // Spring Data R2DBC automatically implements the methods from Read/Write
    // because they match the standard signatures (save, findById, etc.)
}
