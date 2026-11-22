package io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemDomainError;
import io.github.simonet99.Domain.TodoItem.TodoItemId;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.persistence.Repository;
import io.github.simonet99.ports.inbound.Command;
import io.github.simonet99.ports.inbound.CommandHandler;
import io.github.simonet99.ports.inbound.HandlerNone;
import io.github.simonet99.ports.inbound.HandlerResult;

import java.util.Objects;
import java.util.Optional;

public final class CloseTodoItem implements CommandHandler<CloseTodoItemCommand, HandlerNone, CloseTodoItemErrors>, Command {

    private final Repository<TodoItem, TodoItemId> todoItemRepository;

    public CloseTodoItem(Repository<TodoItem, TodoItemId> todoItemRepository) {
        this.todoItemRepository = Objects.requireNonNull(todoItemRepository);
    }

    @Override
    public HandlerResult<HandlerNone, CloseTodoItemErrors> handle(CloseTodoItemCommand closeTodoItemCommand) {

        TodoItemId todoItemId = new TodoItemId(closeTodoItemCommand.todoItemId());

        Optional<TodoItem> todoItem = this.todoItemRepository.findById(todoItemId);

        if (todoItem.isEmpty()) {
            return HandlerResult.err(new CloseTodoItemErrors.TodoItemNotFound());
        }

        DomainResult<DomainNone, TodoItemDomainError> result = todoItem.get().closeItem();

        if (result.isOk()) {
            return HandlerResult.ok(HandlerNone.INSTANCE);
        }

        TodoItemDomainError domainError = result.getError()
                .orElseThrow(() -> new IllegalStateException("Domain error missing from failed result"));
        if (domainError instanceof TodoItemDomainError.AlreadyClosed) {
            return HandlerResult.err(new CloseTodoItemErrors.TodoItemAlreadyClosed());
        }

        throw new IllegalStateException("Unexpected domain error while closing a todo item");

    }
}
