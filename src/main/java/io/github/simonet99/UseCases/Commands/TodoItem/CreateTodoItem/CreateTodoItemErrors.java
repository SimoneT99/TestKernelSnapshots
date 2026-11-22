package io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface CreateTodoItemErrors extends HandlerError
        permits CreateTodoItemErrors.InvalidLabel {

    record InvalidLabel() implements CreateTodoItemErrors {
    }
}