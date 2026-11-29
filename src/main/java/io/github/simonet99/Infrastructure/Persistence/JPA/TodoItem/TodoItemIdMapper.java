package io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;

import java.util.UUID;

public final class TodoItemIdMapper implements IIdMapper<TodoItemId, UUID> {

    @Override
    public UUID toRecordID(TodoItemId aggregateId) {
        return aggregateId.value();
    }

    @Override
    public TodoItemId fromRecordID(UUID recordId) {
        return new TodoItemId(recordId);
    }
}
