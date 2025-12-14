package com.example.ElasticSearchBook.validator;

import lombok.NonNull;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public abstract class BaseValidationRule<T> implements ValidationStep<T> {

    protected Mono<ValidationResult> checkExists(
            final @NonNull Long id,
            final @NonNull ReactiveCrudRepository<?, Long> repository,
            final @NonNull String fieldName
    ) {

        return repository.existsById(id)
                .map((final Boolean exists) -> {
                    if (!exists) {
                        return ValidationResult.of(fieldName, "Entity with ID " + id + " not found");
                    }
                    return ValidationResult.ok();
                });
    }
}
