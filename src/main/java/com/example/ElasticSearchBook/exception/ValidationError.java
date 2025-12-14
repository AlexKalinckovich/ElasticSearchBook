package com.example.ElasticSearchBook.exception;

import lombok.Builder;

@Builder
public record ValidationError(String field, String message) { }
