package com.example.ElasticSearchBook.config.init;

import reactor.core.publisher.Mono;

public interface StartupAction {
    Mono<Void> execute();
    StartupPriority getPriority();
}