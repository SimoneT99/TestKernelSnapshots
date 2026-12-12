package io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface CloseTodoItemErrors extends HandlerError
        permits CloseTodoItemErrors.InvalidUUID,
        CloseTodoItemErrors.TodoItemNotFound,
        CloseTodoItemErrors.TodoItemAlreadyClosed,
        CloseTodoItemErrors.TodoItemAlreadyDeleted{

    record InvalidUUID() implements CloseTodoItemErrors {}
    record TodoItemNotFound() implements CloseTodoItemErrors {}
    record TodoItemAlreadyClosed() implements CloseTodoItemErrors {}
    record TodoItemAlreadyDeleted() implements CloseTodoItemErrors {}
}