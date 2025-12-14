package com.example.ElasticSearchBook.mapper.dto.author;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

public class AuthorDto {

    @Data
    @Builder
    public static class CreateRequest {
        @NotBlank(message = "Full name is required")
        @Size(min = 2, max = 100)
        private String fullName;

        @Size(max = 2000)
        private String biography;
    }

    @Data
    @Builder
    public static class UpdateRequest {
        @NotBlank(message = "Full name is required")
        private String fullName;

        @Size(max = 2000)
        private String biography;
    }

    @Data
    @Builder
    public static class PatchRequest {
        @Size(min = 2, max = 100)
        private String fullName;

        @Size(max = 2000)
        private String biography;
    }

    @Data
    @Builder
    public static class Response {
        private Long id;
        private String fullName;
        private String biography;
    }
}
