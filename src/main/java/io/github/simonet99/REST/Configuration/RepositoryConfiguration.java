package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Infrastructure.Persistence.JPA.IIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.IMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.JPARepository;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemRecord;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemId;
import io.github.simonet99.persistence.Repository;

import java.util.UUID;

@Configuration
public class RepositoryConfiguration {

    @Bean
    IIdMapper<TodoItemId, UUID> todoItemIdMapper(){
        return new TodoItemIdMapper();
    }

    @Bean
    IMapper<TodoItem, TodoItemRecord> todoItemMapper(
            IIdMapper<TodoItemId, UUID> todoItemIdMapper
    ){
        return new TodoItemMapper(todoItemIdMapper);
    }

    @Bean
    Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository(
            IMapper<TodoItem, TodoItemRecord> todoItemRecordIMapper,
            IIdMapper<TodoItemId, UUID> todoItemIdMapper,
            EntityManager entityManager) {
        return new JPARepository<TodoItem, TodoItemId, UUID, TodoItemRecord>(
            TodoItemRecord.class,
            todoItemRecordIMapper,
            todoItemIdMapper,
            entityManager
        );
    }
}