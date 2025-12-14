package com.example.ElasticSearchBook.validator.business.author;

import com.example.ElasticSearchBook.mapper.dto.author.AuthorDto;
import com.example.ElasticSearchBook.model.entity.Author;
import com.example.ElasticSearchBook.repository.author.AuthorRepository;
import com.example.ElasticSearchBook.validator.ValidationArgs;
import com.example.ElasticSearchBook.validator.ValidationResult;
import com.example.ElasticSearchBook.validator.annotation.ValidationRule;
import com.example.ElasticSearchBook.validator.ValidationStep;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import reactor.core.publisher.Mono;

@ValidationRule(target = AuthorDto.CreateRequest.class, priority = 20)
@RequiredArgsConstructor
public class AuthorUniqueNameRule implements ValidationStep<AuthorDto.CreateRequest> {

    private final AuthorRepository authorRepository;

    @Override
    public Mono<ValidationResult> validate(final @NonNull AuthorDto. CreateRequest createRequest, final @NonNull ValidationArgs args) {
        final String authorName = createRequest.getFullName();
        if (authorName == null || authorName.isBlank()) {
            return Mono.just(ValidationResult.of("fullName", "Author must have full name"));
        }

        return authorRepository.findAll(Sort.unsorted())
                .filter((final Author a) -> a.getFullName().equalsIgnoreCase(authorName))
                .hasElements()
                .map((final Boolean exists) -> {
                    if (exists) {
                        return ValidationResult.of("fullName", "Author already exists");
                    }
                    return ValidationResult.ok();
                });
    }
}
