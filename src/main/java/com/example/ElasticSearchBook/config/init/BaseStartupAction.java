package com.example.ElasticSearchBook.config.init;

import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Subscription;
import reactor.core.publisher.Mono;

@Slf4j
public abstract class BaseStartupAction implements StartupAction {

    protected abstract Mono<Void> perform();

    protected abstract String getActionName();

    @Override
    public Mono<Void> execute() {
        return perform()
                .doOnSubscribe((final Subscription s) -> log.info("🚀 Starting Action: {}", getActionName()))
                .doOnSuccess((final Void v) -> log.info("✅ Completed Action: {}", getActionName()))
                .doOnError((final Throwable e) -> log.error("❌ Failed Action: {}", getActionName(), e));
    }
}
