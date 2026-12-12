package io.github.simonet99.UseCases.Commands.TodoItem.DeleteTodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemDomainError;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.persistence.Repository;
import io.github.simonet99.ports.inbound.CommandHandler;
import io.github.simonet99.ports.inbound.HandlerNone;
import io.github.simonet99.ports.inbound.HandlerResult;

import java.util.Objects;
import java.util.Optional;

public final class DeleteTodoItem implements CommandHandler<DeleteTodoItemCommand, HandlerNone, DeleteTodoItemErrors> {

    private final Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository;

    public DeleteTodoItem(Repository<TodoItem, TodoItemId, RepositoryError> todoItemRepository) {
        this.todoItemRepository = Objects.requireNonNull(todoItemRepository);
    }

    @Override
    public HandlerResult<HandlerNone, DeleteTodoItemErrors> handle(DeleteTodoItemCommand deleteTodoItemCommand) {

        TodoItemId todoItemId = new TodoItemId(deleteTodoItemCommand.todoItemId());

        Optional<TodoItem> todoItem = this.todoItemRepository.findById(todoItemId);

        if (todoItem.isEmpty()) {
            return HandlerResult.err(new DeleteTodoItemErrors.TodoItemNotFound());
        }

        DomainResult<DomainNone, TodoItemDomainError> result = todoItem.get().deleteItem();

        if (result.isOk()) {
            DomainResult<DomainNone, RepositoryError> saveResult = this.todoItemRepository.save(todoItem.get());
            if (!saveResult.isOk()) {
                throw new IllegalStateException("Unable to persist the deleted todo item");
            }
            return HandlerResult.ok(HandlerNone.INSTANCE);
        }

        TodoItemDomainError domainError = result.getError()
                .orElseThrow(() -> new IllegalStateException("Domain error missing from failed result"));
        if (domainError instanceof TodoItemDomainError.CannotDeleteClosedItem) {
            return HandlerResult.err(new DeleteTodoItemErrors.TodoItemAlreadyClosed());
        }

        throw new IllegalStateException("Unexpected domain error while deleting a todo item");
    }
}
