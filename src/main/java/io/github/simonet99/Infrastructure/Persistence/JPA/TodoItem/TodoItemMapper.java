package io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem;

import io.github.simonet99.Domain.TodoItem.*;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemLabel;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemState;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IMapper;


import java.util.Objects;
import java.util.UUID;

public final class TodoItemMapper implements IMapper<TodoItem, TodoItemRecord> {

    private IIdMapper<TodoItemId, UUID> idMapper;

    public TodoItemMapper(IIdMapper<TodoItemId, UUID> idMapper) {
        this.idMapper = idMapper;
    }

    @Override
    public TodoItemRecord toRecord(TodoItem aggregate) {
        Objects.requireNonNull(aggregate);
        TodoItemSnapshot snapshot = aggregate.buildSnapshot();
        return new TodoItemRecord(
                snapshot.id().value(),
                snapshot.label().todoItemLabel(),
                snapshot.state().name());
    }

    @Override
    public TodoItem fromRecord(TodoItemRecord record) {
        Objects.requireNonNull(record);
        TodoItemSnapshot snapshot = new TodoItemSnapshot(
                this.idMapper.fromRecordID(record.getId()),
                new TodoItemLabel(record.getLabel()),
                TodoItemState.valueOf(record.getState()));
        return TodoItem.restore(snapshot);
    }
}
