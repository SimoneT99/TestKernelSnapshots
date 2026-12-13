package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Domain.Objective.Objective;
import io.github.simonet99.Domain.Objective.ObjectiveId;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.JPARepository;
import io.github.simonet99.Infrastructure.Persistence.JPA.Objective.Loaders.ObjectiveStatusDataLoader;
import io.github.simonet99.Infrastructure.Persistence.JPA.Objective.ObjectiveIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Objective.ObjectiveMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Objective.ObjectiveRecord;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.Loaders.GetTodoItemsDataLoader;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.TodoItemRecord;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.UseCases.Queries.Objective.Dtos.ObjectiveStatusDto;
import io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus.ObjectiveStatusDataQuery;
import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems.GetTodoItemDataQuery;
import io.github.simonet99.ports.outbound.IDataLoader;
import jakarta.persistence.EntityManager;
import org.springframework.context.ApplicationEventPublisher;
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
            ApplicationEventPublisher eventPublisher,
            EntityManager entityManager) {
        return new JPARepository<TodoItem, TodoItemId, UUID, TodoItemRecord>(
            TodoItemRecord.class,
            todoItemRecordIMapper,
            todoItemIdMapper,
            eventPublisher,
            entityManager
        );
    }

    @Bean
    IIdMapper<ObjectiveId, UUID> objectiveIdMapper(){
        return new ObjectiveIdMapper();
    }

    @Bean
    IMapper<Objective, ObjectiveRecord> objectiveMapper(
            IIdMapper<ObjectiveId, UUID> objectiveIdMapper,
            IIdMapper<TodoItemId, UUID> todoItemIdMapper
    ){
        return new ObjectiveMapper(objectiveIdMapper, todoItemIdMapper);
    }

    @Bean
    Repository<Objective, ObjectiveId, RepositoryError> objectiveRepository(
            IMapper<Objective, ObjectiveRecord> objectiveMapper,
            IIdMapper<ObjectiveId, UUID> objectiveIdMapper,
            ApplicationEventPublisher eventPublisher,
            EntityManager entityManager) {
        return new JPARepository<Objective, ObjectiveId, UUID, ObjectiveRecord>(
                ObjectiveRecord.class,
                objectiveMapper,
                objectiveIdMapper,
                eventPublisher,
                entityManager
        );
    }


    //Data Loaders

    @Bean
    IDataLoader<TodoItemDto, GetTodoItemDataQuery> getTodoItemsDataLoader(
            EntityManager entityManager
    ){
        return new GetTodoItemsDataLoader(entityManager);
    }


    @Bean
    IDataLoader<ObjectiveStatusDto, ObjectiveStatusDataQuery> getObjectiveStatusDataLoader(
            EntityManager entityManager
    ){
        return new ObjectiveStatusDataLoader(entityManager);
    }
}