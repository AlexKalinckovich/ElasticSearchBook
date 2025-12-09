package com.example.ElasticSearchBook.config.elasticSearch;

import lombok.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ReactiveElasticsearchConfiguration;
import org.springframework.data.elasticsearch.repository.config.EnableReactiveElasticsearchRepositories;

import java.net.URI;

@Configuration
@EnableReactiveElasticsearchRepositories
public class ElasticsearchConfig extends ReactiveElasticsearchConfiguration {

    @Value("${infrastructure.elasticsearch.url}")
    private String elasticUrl;

    @Value("${infrastructure.elasticsearch.username:elastic}")
    private String username;

    @Value("${infrastructure.elasticsearch.password}")
    private String password;

    @Override
    @NonNull
    public ClientConfiguration clientConfiguration() {
        final URI uri = URI.create(elasticUrl);

        return ClientConfiguration.builder()
                .connectedTo(uri.getAuthority())
                .withBasicAuth(username, password)
                .build();
    }
}