package io.github.simonet99.Domain.TodoItem;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemLabel;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemState;

public record TodoItemSnapshot(
        TodoItemId id,
        TodoItemLabel label,
        TodoItemState state
) {
}
