package com.example.ElasticSearchBook.config.statusStrategies.debezium;

import com.example.ElasticSearchBook.config.model.debezium.DebeziumProperties;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class DebeziumClient {

    private final WebClient.Builder webClientBuilder;
    private final DebeziumProperties properties;
    private final StrategyRegistry strategyRegistry;

    public Mono<Void> registerConnector(final @NonNull DebeziumConnectorRequest request) {
        return webClientBuilder.baseUrl(properties.getUrl())
                .build()
                .post()
                .uri("/connectors")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchangeToMono((final ClientResponse response) ->
                        strategyRegistry.get(response.statusCode().value())
                                .handle(response)
                );
    }
}