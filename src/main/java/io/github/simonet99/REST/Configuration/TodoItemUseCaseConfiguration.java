package io.github.simonet99.REST.Configuration;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemId;
import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItem;
import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItemCommand;
import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItemErrors;
import io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem.CreateTodoItem;
import io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem.CreateTodoItemCommand;
import io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem.CreateTodoItemErrors;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemErrors;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemQuery;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemQueryHandler;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.TodoItemDto;
import io.github.simonet99.ports.inbound.QueryHandler;
import io.github.simonet99.ports.inbound.CommandHandler;
import io.github.simonet99.ports.inbound.HandlerNone;
import io.github.simonet99.persistence.Repository;
import java.util.UUID;


@Configuration
public class TodoItemUseCaseConfiguration {

    @Bean
    CommandHandler<CreateTodoItemCommand, UUID, CreateTodoItemErrors> createTodoItem(
            Repository<TodoItem, TodoItemId, RepositoryError> repository) {
        return new CreateTodoItem(repository);
    }

    @Bean
    CommandHandler<CloseTodoItemCommand, HandlerNone, CloseTodoItemErrors> closeTodoItem(
            Repository<TodoItem, TodoItemId, RepositoryError> repository) {
        return new CloseTodoItem(repository);
    }

    @Bean
    QueryHandler<GetTodoItemQuery, TodoItemDto, GetTodoItemErrors> getTodoItem(
            Repository<TodoItem, TodoItemId, RepositoryError> repository) {
        return new GetTodoItemQueryHandler(repository);
    }
}