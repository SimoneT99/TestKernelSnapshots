package io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.persistence.Repository;
import io.github.simonet99.ports.inbound.HandlerResult;
import io.github.simonet99.ports.inbound.QueryHandler;

import java.util.Objects;
import java.util.Optional;

public final class GetTodoItemQueryHandler implements QueryHandler<GetTodoItemQuery, TodoItemDto, GetTodoItemErrors> {

    private final Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository;

    public GetTodoItemQueryHandler(Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository) {
        this.todoItemRepository = Objects.requireNonNull(todoItemRepository);
    }

    @Override
    public HandlerResult<TodoItemDto, GetTodoItemErrors> handle(GetTodoItemQuery getTodoItemQuery) {

        TodoItemId todoItemId;

        try{
            todoItemId = new TodoItemId(getTodoItemQuery.todoItemId());
        }catch (
               Exception e
        ){
            return HandlerResult.err(new GetTodoItemErrors.InvalidUUID());
        }

        Optional<TodoItem> todoItem = this.todoItemRepository.findById(todoItemId);

        if(todoItem.isEmpty()){
            return HandlerResult.err(new GetTodoItemErrors.TodoItemNotFound());
        }

        return HandlerResult.ok(TodoItemDto.fromTodoItem(todoItem.get()));

    }
}
