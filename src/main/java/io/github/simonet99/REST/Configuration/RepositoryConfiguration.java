package io.github.simonet99.REST.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.InMemoryRepository;
import io.github.simonet99.persistence.Repository;

@Configuration
public class RepositoryConfiguration {

    @Bean
    Repository<TodoItem, TodoItemId> todoItemRepository() {
        return new InMemoryRepository<>();
    }
}