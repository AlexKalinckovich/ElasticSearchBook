package com.example.ElasticSearchBook.exception;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class ErrorResponse {
    private int status;
    private String error;
    private Instant timestamp;
    private List<ValidationError> details;
}
