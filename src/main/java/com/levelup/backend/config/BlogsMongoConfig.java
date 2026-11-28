package com.levelup.backend.config;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
@Configuration
@EnableMongoRepositories(basePackages="com.levelup.backend.repository.blogs", mongoTemplateRef="blogsMongoTemplate")
public class BlogsMongoConfig {
 @Bean(destroyMethod="close") public MongoClient blogsMongoClient(@Value("${spring.mongodb.uri}") String uri){return MongoClients.create(uri);}
 @Bean(name="blogsMongoTemplate") public MongoTemplate blogsMongoTemplate(@Qualifier("blogsMongoClient") MongoClient client){return new MongoTemplate(client,"levelup_blogs");}
}
