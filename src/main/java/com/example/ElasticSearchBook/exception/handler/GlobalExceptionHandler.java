package com.example.ElasticSearchBook.exception.handler;

import com.example.ElasticSearchBook.exception.ErrorResponse;
import com.example.ElasticSearchBook.exception.ValidationError;
import com.example.ElasticSearchBook.exception.customExceptions.BusinessValidationException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(final @NonNull BusinessValidationException ex) {
        log.warn("Business validation failed: {}", ex.getMessage());
        return buildResponse(HttpStatus.BAD_REQUEST, "Business Validation Error", ex.getErrors());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(final @NonNull ConstraintViolationException ex) {
        log.warn("Structural validation failed");
        final List<ValidationError> errors = ex.getConstraintViolations().stream()
                .map((final ConstraintViolation<?> violation) -> ValidationError.builder()
                        .field(violation.getPropertyPath().toString())
                        .message(violation.getMessage())
                        .build())
                .collect(Collectors.toList());
        return buildResponse(HttpStatus.BAD_REQUEST, "Validation Error", errors);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponse> handleWebExchangeBind(final @NonNull WebExchangeBindException ex) {
        final List<ValidationError> errors = ex.getBindingResult().getFieldErrors().stream()
                .map((final FieldError error) -> ValidationError.builder()
                        .field(error.getField())
                        .message(error.getDefaultMessage())
                        .build())
                .collect(Collectors.toList());
        return buildResponse(HttpStatus.BAD_REQUEST, "Invalid CreateRequest", errors);
    }

    private ResponseEntity<ErrorResponse> buildResponse(final @NonNull HttpStatus status, final @NonNull String error, final @NonNull List<ValidationError> details) {
        return ResponseEntity.status(status)
                .body(ErrorResponse.builder()
                    .status(status.value())
                    .error(error)
                    .timestamp(Instant.now())
                    .details(details)
                    .build()
                );
    }
}