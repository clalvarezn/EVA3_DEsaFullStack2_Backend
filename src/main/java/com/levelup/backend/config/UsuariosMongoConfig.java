
package com.levelup.backend.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
    basePackages = "com.levelup.backend.repository.usuarios",
    mongoTemplateRef = "usuariosMongoTemplate"
)
public class UsuariosMongoConfig {

    @Bean(destroyMethod = "close")
    public MongoClient usuariosMongoClient(
            @Value("${spring.mongodb.uri}") String uri) {
        return MongoClients.create(uri);
    }

    @Bean(name = "usuariosMongoTemplate")
    public MongoTemplate usuariosMongoTemplate(
            @Qualifier("usuariosMongoClient") MongoClient usuariosMongoClient) {
        return new MongoTemplate(usuariosMongoClient, "levelup_usuarios");
    }
}
