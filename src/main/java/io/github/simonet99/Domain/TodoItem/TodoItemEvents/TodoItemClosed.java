package io.github.simonet99.Domain.TodoItem.TodoItemEvents;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.event.EventId;
import io.github.simonet99.event.IDomainEvent;

import java.time.Instant;
import java.util.Objects;

public record TodoItemClosed(
        EventId eventId,
        TodoItemId aggregateId,
        Instant occurredAt
) implements IDomainEvent<TodoItemId> {

    public TodoItemClosed {
        Objects.requireNonNull(eventId);
        Objects.requireNonNull(aggregateId);
        Objects.requireNonNull(occurredAt);
    }

    public static TodoItemClosed fromTodoItemId(TodoItemId todoItemId){

        Objects.requireNonNull(todoItemId, "Todoitem id cannot be null");

        return new TodoItemClosed(
                EventId.newId(),
                todoItemId,
                Instant.now()
        );
    }
}