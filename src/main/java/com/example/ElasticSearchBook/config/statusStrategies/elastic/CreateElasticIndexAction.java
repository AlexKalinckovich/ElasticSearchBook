package com.example.ElasticSearchBook.config.statusStrategies.elastic;

import com.example.ElasticSearchBook.config.init.BaseStartupAction;
import com.example.ElasticSearchBook.config.init.StartupPriority;
import com.example.ElasticSearchBook.model.readModel.BookDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.core.ReactiveElasticsearchOperations;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CreateElasticIndexAction extends BaseStartupAction {
    private static final String ACTION_NAME = "Elasticsearch Index Creation (books)";

    private final ReactiveElasticsearchOperations operations;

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
        final IndexCoordinates index = IndexCoordinates.of("books");

        return operations.indexOps(index)
                .exists()
                .flatMap((final Boolean exists) -> {
                    if (exists) {
                        return Mono.empty();
                    }
                    return operations.indexOps(BookDocument.class).createWithMapping();
                })
                .then();
    }
}
