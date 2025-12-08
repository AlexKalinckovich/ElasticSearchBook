package com.example.ElasticSearchBook.config.statusStrategies.debezium;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface HttpStatusStrategy {
    Mono<Void> handle(final ClientResponse response);
}

@Slf4j
@Component
class ConflictStrategy implements HttpStatusStrategy {
    @Override
    public Mono<Void> handle(final ClientResponse response) {
        log.info("Resource already exists (409). Operation idempotent.");
        return response.releaseBody();
    }
}

@Slf4j
@Component
class DefaultErrorStrategy implements HttpStatusStrategy {
    @Override
    public Mono<Void> handle(final ClientResponse response) {
        return response.createException()
                .flatMap((final WebClientResponseException error) -> {
                    log.error("Downstream service error: {}", error.getMessage());
                    return Mono.error(error);
                });
    }
}

@Component
@Slf4j
class SuccessStrategy implements HttpStatusStrategy {
    @Override
    public Mono<Void> handle(final ClientResponse response) {
        log.info("Operation successful: {}", response.statusCode());
        return response.releaseBody();
    }
}

@Component
class StrategyRegistry {

    private final Map<Integer, HttpStatusStrategy> strategies = new ConcurrentHashMap<>();
    private final HttpStatusStrategy defaultStrategy;

    public StrategyRegistry(final ConflictStrategy conflict,
                            final SuccessStrategy success,
                            final DefaultErrorStrategy error) {
        this.defaultStrategy = error;

        strategies.put(HttpStatus.OK.value(), success);
        strategies.put(HttpStatus.CREATED.value(), success);
        strategies.put(HttpStatus.CONFLICT.value(), conflict);
    }

    public HttpStatusStrategy get(int statusCode) {
        return strategies.getOrDefault(statusCode, defaultStrategy);
    }
}