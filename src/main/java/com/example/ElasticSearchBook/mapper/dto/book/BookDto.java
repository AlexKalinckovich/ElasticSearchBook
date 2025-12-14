package com.example.ElasticSearchBook.mapper.dto.book;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Set;

public class BookDto {

    @Data
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "ISBN is required")
        @Size(min = 10, max = 17)
        private String isbn;

        @NotBlank(message = "Title is required")
        @Size(max = 255)
        private String title;

        private String description;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
        private BigDecimal price;

        @NotEmpty(message = "Book must have at least one author")
        private Set<Long> authorIds;

        @NotEmpty(message = "Book must belong to at least one category")
        private Set<Long> categoryIds;
    }

    @Data
    @Builder
    public static class UpdateRequest {
        @NotBlank(message = "ISBN is required")
        @Size(min = 10, max = 17)
        private String isbn;

        @NotBlank(message = "Title is required")
        @Size(max = 255)
        private String title;

        private String description;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal price;

        @NotEmpty(message = "Authors cannot be empty")
        private Set<Long> authorIds;

        @NotEmpty(message = "Categories cannot be empty")
        private Set<Long> categoryIds;
    }

    @Data
    @Builder
    public static class PatchRequest {
        @Size(min = 10, max = 17)
        private String isbn;

        @Size(max = 255)
        private String title;

        private String description;

        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal price;

        private Set<Long> authorIds;

        private Set<Long> categoryIds;
    }

    @Data
    @Builder
    public static class Response {
        private String id;
        private String isbn;
        private String title;
        private String description;
        private BigDecimal price;
        private Boolean active;
        private Instant updatedAt;

        private List<String> authors;
        private List<String> categories;
    }
}
