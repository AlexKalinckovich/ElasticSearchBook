package com.example.ElasticSearchBook.mapper.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

public class CategoryDto {

    @Data
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Category name is required")
        @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
        @Pattern(regexp = "^[a-zA-Z0-9\\s-]+$", message = "Name can only contain letters, numbers, and hyphens")
        private String name;

        @Size(max = 500, message = "Description must be under 500 characters")
        private String description;
    }

    @Data
    @Builder
    public static class UpdateRequest {
        @NotBlank(message = "Category name is required")
        @Size(min = 3, max = 50)
        private String name;

        @Size(max = 500)
        private String description;
    }

    @Data
    @Builder
    public static class PatchRequest {
        @Size(min = 3, max = 50)
        @Pattern(regexp = "^[a-zA-Z0-9\\s-]+$")
        private String name;

        @Size(max = 500)
        private String description;
    }

    @Data
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private String description;
    }
}