package com.example.ElasticSearchBook.config.model.debezium;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Configuration
@ConfigurationProperties(prefix = "infrastructure.debezium")
@Data
public class DebeziumProperties {
    private int dbPort;

    private String url;
    private String connectorName;
    private String dbHostname;
    private String dbUser;
    private String dbPassword;
    private String dbName;
}
