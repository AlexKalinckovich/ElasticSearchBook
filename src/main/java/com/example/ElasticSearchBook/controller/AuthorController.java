package com.example.ElasticSearchBook.controller;

import com.example.ElasticSearchBook.mapper.dto.author.AuthorDto;
import com.example.ElasticSearchBook.service.author.AuthorService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public Mono<ResponseEntity<AuthorDto.Response>> create(
            final @RequestBody @NonNull AuthorDto.CreateRequest request
    ) {
        return authorService.create(request)
                .map((final AuthorDto.Response response) ->
                        ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<AuthorDto.Response>> update(
            final @PathVariable @NonNull Long id,
            final @RequestBody @NonNull AuthorDto.UpdateRequest request
    ) {
        return authorService.update(id, request)
                .map(ResponseEntity::ok);
    }

    @PatchMapping("/{id}")
    public Mono<ResponseEntity<AuthorDto.Response>> patch(
            final @PathVariable @NonNull Long id,
            final @RequestBody @NonNull AuthorDto.PatchRequest request
    ) {
        return authorService.patch(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(final @PathVariable @NonNull Long id) {
        return authorService.delete(id)
                .thenReturn(ResponseEntity.noContent().build());
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<AuthorDto.Response>> getById(final @PathVariable @NonNull Long id) {
        return authorService.getById(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    public Mono<ResponseEntity<Flux<AuthorDto.Response>>> getAll(
            final @RequestParam(defaultValue = "0") int page,
            final @RequestParam(defaultValue = "10") int size,
            final @RequestParam(defaultValue = "id") String sort
    ) {
        final PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sort));

        return Mono.just(ResponseEntity.ok(authorService.getAll(pageRequest)));
    }
}
