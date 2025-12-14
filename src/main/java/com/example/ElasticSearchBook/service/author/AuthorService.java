package com.example.ElasticSearchBook.service.author;

import com.example.ElasticSearchBook.exception.customExceptions.BusinessValidationException;
import com.example.ElasticSearchBook.mapper.dto.author.AuthorDto;
import com.example.ElasticSearchBook.mapper.mappers.author.AuthorMapper;
import com.example.ElasticSearchBook.model.entity.Author;
import com.example.ElasticSearchBook.repository.author.AuthorRepository;
import com.example.ElasticSearchBook.validator.ValidationArgs;
import com.example.ElasticSearchBook.validator.business.ValidationRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorMapper mapper;
    private final ValidationRegistry validator;

    @Transactional
    public Mono<AuthorDto.Response> create(final AuthorDto.CreateRequest request) {
        return validator.validate(request)
                .map(mapper::toEntity)
                .flatMap(repository::save)
                .map(mapper::toResponse)
                .doOnSuccess(a -> log.info("Created Author: {}", a.getId()));
    }

    @Transactional
    public Mono<AuthorDto.Response> update(final Long id, final AuthorDto.UpdateRequest request) {
        return validator.validate(request, ValidationArgs.withId(id))
                .flatMap((final AuthorDto.UpdateRequest req) -> repository.findById(id))
                .map((final Author existing) -> {
                    mapper.updateEntityFromDto(request, existing);
                    return existing;
                })
                .flatMap(repository::save)
                .map(mapper::toResponse);
    }

    @Transactional
    public Mono<AuthorDto.Response> patch(final Long id, final AuthorDto.PatchRequest request) {
        return validator.validate(request, ValidationArgs.withId(id))
                .flatMap((final AuthorDto.PatchRequest req) -> repository.findById(id))
                .map((final Author existing) -> {
                    mapper.patchEntityFromDto(request, existing);
                    return existing;
                })
                .flatMap(repository::save)
                .map(mapper::toResponse);
    }

    @Transactional
    public Mono<Void> delete(final Long id) {
        return findEntityById(id)
                .flatMap((final Author existing) -> repository.deleteById(id));
    }

    @Transactional(readOnly = true)
    public Flux<AuthorDto.Response> getAll(final Pageable pageable) {
        return repository.findAllBy(pageable)
                .map(mapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Mono<AuthorDto.Response> getById(final Long id) {
        return findEntityById(id)
                .map(mapper::toResponse);
    }

    private Mono<Author> findEntityById(final Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new BusinessValidationException("Author not found: " + id)));
    }
}
