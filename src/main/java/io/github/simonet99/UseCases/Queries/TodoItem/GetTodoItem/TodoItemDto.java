package io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.ports.inbound.HandlerResult;

public record TodoItemDto(
        String label,
        String status
) {
    public TodoItemDto {
        if(label == null || status == null) {
            throw new IllegalArgumentException("Label and status cannot be null");
        }
    }

    public static TodoItemDto fromTodoItem(TodoItem todoItem) {
        return new TodoItemDto(
                todoItem.getTodoItemLabel().todoItemLabel(),
                todoItem.getTodoItemState().toString()
        );
    }
}
