package com.example.ElasticSearchBook.config.init;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum StartupPriority {
    BOOTSTRAP_CHECKS(10),
    DATABASE_MIGRATION(20),
    INFRASTRUCTURE_SETUP(30),
    APP_WARMUP(40);

    private final int order;
}
