package io.github.simonet99.Domain.TodoItem;

import io.github.simonet99.model.AggregateId;
import java.util.UUID;

public record TodoItemId(UUID uuid) implements AggregateId<UUID> {
    @Override
    public UUID value() {
        return null;
    }
}
