package com.example.ElasticSearchBook.validator.jakarta;

import com.example.ElasticSearchBook.exception.ValidationError;
import com.example.ElasticSearchBook.mapper.dto.author.AuthorDto;
import com.example.ElasticSearchBook.validator.ValidationArgs;
import com.example.ElasticSearchBook.validator.annotation.GlobalValidationRule;
import com.example.ElasticSearchBook.validator.ValidationResult;
import com.example.ElasticSearchBook.validator.ValidationStep;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@GlobalValidationRule
public class JakartaValidationStep implements ValidationStep<AuthorDto.CreateRequest> {

    private final Validator validator;

    private ValidationResult toResult(final Set<ConstraintViolation<AuthorDto.CreateRequest>> violations) {
        if (violations.isEmpty()) {
            return ValidationResult.ok();
        }
        final List<ValidationError> errors = violations.stream()
                .map((final ConstraintViolation<AuthorDto.CreateRequest> v) ->
                        new ValidationError(v.getPropertyPath().toString(), v.getMessage()))
                .collect(Collectors.toList());
        return new ValidationResult(errors);
    }

    @Override
    public Mono<ValidationResult> validate(final @NonNull AuthorDto.CreateRequest createRequest, final @NonNull ValidationArgs args) {
        return Mono.fromCallable(() -> validator.validate(createRequest))
                .map(this::toResult);
    }
}
