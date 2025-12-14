package com.example.ElasticSearchBook.validator;

import lombok.NonNull;
import reactor.core.publisher.Mono;

@FunctionalInterface
public interface ValidationStep<T> {
    Mono<ValidationResult> validate(final @NonNull T request, final @NonNull ValidationArgs args);
}
