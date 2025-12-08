package com.example.ElasticSearchBook.config.init;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.reactivestreams.Subscription;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.List;
@Component
@RequiredArgsConstructor
@Slf4j
public class AppInitializer implements CommandLineRunner {

    private final List<StartupAction> startupActions;

    @Override
    public void run(final String... args) {
        Flux.fromIterable(startupActions)
                .sort(
                        Comparator.comparingInt(
                                (final StartupAction a) -> a.getPriority().getOrder()
                        )
                )
                .concatMap(this::executeAction)
                .subscribe();
    }

    @NonNull
    private Mono<Void> executeAction(final @NonNull StartupAction action) {
        return action.execute()
                .doOnSubscribe((final Subscription s) -> log.info("Starting: {}", action.getClass().getSimpleName()))
                .doOnError((final Throwable e) -> log.error("Failed: {}", action.getClass().getSimpleName(), e));
    }
}
