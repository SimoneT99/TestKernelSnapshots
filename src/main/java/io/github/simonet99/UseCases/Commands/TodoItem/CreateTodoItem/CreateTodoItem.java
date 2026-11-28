package io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemId;
import io.github.simonet99.Domain.TodoItem.TodoItemLabel;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.error.DomainError;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.persistence.Repository;
import io.github.simonet99.ports.inbound.CommandHandler;
import io.github.simonet99.ports.inbound.HandlerResult;

import java.util.Objects;
import java.util.UUID;

public final class CreateTodoItem implements CommandHandler<CreateTodoItemCommand, UUID, CreateTodoItemErrors> {

    private final Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository;

    public CreateTodoItem(Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository) {
        this.todoItemRepository = Objects.requireNonNull(todoItemRepository);
    }


    @Override
    public HandlerResult<UUID, CreateTodoItemErrors> handle(CreateTodoItemCommand createTodoItemCommand) {
        TodoItemLabel label;
        try {
            label = new TodoItemLabel(createTodoItemCommand.todoItemLabel());
        } catch (IllegalArgumentException e) {
            return HandlerResult.err(new CreateTodoItemErrors.InvalidLabel());
        }

        TodoItemId todoItemId = new TodoItemId(UUID.randomUUID()); //NOTE: possible issue
        TodoItem todoItem = new TodoItem(todoItemId, label);

        DomainResult<DomainNone, RepositoryError> saveResult = this.todoItemRepository.save(todoItem);

        if (!saveResult.isOk()) {
            throw new IllegalStateException("Unable to persist the new todo item");
        }

        return HandlerResult.ok(todoItemId.uuid());
    }
}