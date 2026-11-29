package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventRegistry;
import io.github.simonet99.Infrastructure.Persistence.JPA.JPARepository;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.Loaders.GetTodoItemsDataLoader;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemRecord;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems.GetTodoItemDataQuery;
import io.github.simonet99.ports.outbound.IDataLoader;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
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
            IDomainEventRegistry domainEventRegistry,
            EntityManager entityManager) {
        return new JPARepository<TodoItem, TodoItemId, UUID, TodoItemRecord>(
            TodoItemRecord.class,
            todoItemRecordIMapper,
            todoItemIdMapper,
            domainEventRegistry,
            entityManager
        );
    }


    @Bean
    IDataLoader<TodoItemDto, GetTodoItemDataQuery> getTodoItemsDataLoader(
            EntityManager entityManager
    ){
        return new GetTodoItemsDataLoader(entityManager);
    }
}