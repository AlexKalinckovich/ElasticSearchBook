package com.example.ElasticSearchBook.repository;

import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.Repository;
import reactor.core.publisher.Mono;

@NoRepositoryBean
public interface WriteRepository<T, ID> extends Repository<T, ID> {

    Mono<T> save(T entity);

    Mono<Void> deleteById(ID id);
}
