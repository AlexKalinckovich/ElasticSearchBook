package com.example.ElasticSearchBook.config.statusStrategies.debezium;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;


@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DebeziumConnectorRequest {

    @JsonProperty("name")
    private String name;

    @JsonProperty("config")
    private Map<String, String> config;

    public static DebeziumConnectorRequest createPostgresConfig(
            final String connectorName,
            final String dbHost,
            final int dbPort,
            final String dbUser,
            final String dbPassword,
            final String dbName
    ) {
        return DebeziumConnectorRequest.builder()
                .name(connectorName)
                .config(Map.of(
                        "connector.class", "io.debezium.connector.postgresql.PostgresConnector",
                        "tasks.max", "1",
                        "database.hostname", dbHost,
                        "database.port", String.valueOf(dbPort),
                        "database.user", dbUser,
                        "database.password", dbPassword,
                        "database.dbname", dbName,
                        "topic.prefix", "bookstore",
                        "plugin.name", "pgoutput",
                        "slot.name", "debezium_slot"
                ))
                .build();
    }
}
