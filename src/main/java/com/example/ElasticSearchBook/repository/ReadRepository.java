package com.example.ElasticSearchBook.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.NoRepositoryBean;

import org.springframework.data.repository.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@NoRepositoryBean
public interface ReadRepository<T, ID> extends Repository<T, ID> {

    Mono<T> findById(ID id);

    Flux<T> findAllBy(Pageable pageable);

    Mono<Boolean> existsById(ID id);
}
