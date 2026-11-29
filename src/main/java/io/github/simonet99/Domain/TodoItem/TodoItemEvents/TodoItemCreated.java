package io.github.simonet99.Domain.TodoItem.TodoItemEvents;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.event.EventId;
import io.github.simonet99.event.IDomainEvent;

import java.time.Instant;
import java.util.Objects;

public record TodoItemCreated(
        EventId eventId,
        TodoItemId aggregateId,
        Instant occurredAt
) implements IDomainEvent<TodoItemId> {

    public TodoItemCreated {
        Objects.requireNonNull(eventId);
        Objects.requireNonNull(aggregateId);
        Objects.requireNonNull(occurredAt);
    }

    public static TodoItemCreated fromTodoItemId(TodoItemId todoItemId){

        Objects.requireNonNull(todoItemId, "Todoitem id cannot be null");

        return new TodoItemCreated(
                EventId.newId(),
                todoItemId,
                Instant.now()
        );
    }
}
