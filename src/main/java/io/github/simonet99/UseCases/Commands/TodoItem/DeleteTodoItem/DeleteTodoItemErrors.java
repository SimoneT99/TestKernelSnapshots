package io.github.simonet99.UseCases.Commands.TodoItem.DeleteTodoItem;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface DeleteTodoItemErrors extends HandlerError
        permits DeleteTodoItemErrors.TodoItemNotFound,
        DeleteTodoItemErrors.TodoItemAlreadyClosed {

    record TodoItemNotFound() implements DeleteTodoItemErrors {}
    record TodoItemAlreadyClosed() implements DeleteTodoItemErrors {}
}
