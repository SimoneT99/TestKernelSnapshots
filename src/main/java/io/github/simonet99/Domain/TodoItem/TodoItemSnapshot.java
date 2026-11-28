package io.github.simonet99.Domain.TodoItem;

public record TodoItemSnapshot(
        TodoItemId id,
        TodoItemLabel label,
        TodoItemState state
) {
}
