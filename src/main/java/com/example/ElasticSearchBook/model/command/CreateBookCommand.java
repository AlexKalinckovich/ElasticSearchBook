package com.example.ElasticSearchBook.model.command;

import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.math.BigDecimal;
import java.util.Set;

@Data
@Builder
public class CreateBookCommand {
    @NonNull private String title;
    @NonNull private String isbn;
    private String description;
    @NonNull private BigDecimal price;

    @NonNull private Set<Long> authorIds;
    @NonNull private Set<Long> categoryIds;
}
