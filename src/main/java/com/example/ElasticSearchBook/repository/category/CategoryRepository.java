package com.example.ElasticSearchBook.repository.category;

import com.example.ElasticSearchBook.model.entity.Category;
import com.example.ElasticSearchBook.repository.ReadRepository;
import com.example.ElasticSearchBook.repository.WriteRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface CategoryRepository extends
        ReactiveSortingRepository<Category, Long>,
        ReadRepository<Category, Long>,
        WriteRepository<Category, Long> {

    Mono<Category> findByName(String name);
}
