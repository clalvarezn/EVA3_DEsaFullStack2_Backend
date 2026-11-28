
package com.levelup.backend.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
    basePackages = "com.levelup.backend.repository.productos",
    mongoTemplateRef = "mongoTemplate"
)
public class ProductosMongoConfig {

    @Bean(destroyMethod = "close")
    @Primary
    public MongoClient mongoClient(
            @Value("${spring.mongodb.uri}") String uri) {
        return MongoClients.create(uri);
    }

    @Bean(name = "mongoTemplate")
    @Primary
    public MongoTemplate mongoTemplate(
            MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, "levelup_productos");
    }
}
