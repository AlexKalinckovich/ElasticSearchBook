package com.example.ElasticSearchBook.config.statusStrategies.debezium;

import com.example.ElasticSearchBook.config.init.BaseStartupAction;
import com.example.ElasticSearchBook.config.init.StartupPriority;
import com.example.ElasticSearchBook.config.model.debezium.DebeziumProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class RegisterDebeziumAction extends BaseStartupAction {

    private static final String ACTION_NAME = "Debezium Connector Registration";

    private final DebeziumProperties properties;
    private final DebeziumClient client;

    @Override
    public StartupPriority getPriority() {
        return StartupPriority.INFRASTRUCTURE_SETUP;
    }

    @Override
    protected String getActionName() {
        return ACTION_NAME;
    }

    @Override
    protected Mono<Void> perform() {
        final DebeziumConnectorRequest request = DebeziumConnectorRequest.createPostgresConfig(
                properties.getConnectorName(),
                properties.getDbHostname(),
                properties.getDbPort(),
                properties.getDbUser(),
                properties.getDbPassword(),
                properties.getDbName()
        );

        return client.registerConnector(request);
    }
}