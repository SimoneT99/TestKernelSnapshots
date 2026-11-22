package io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem;

import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItemErrors;
import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface GetTodoItemErrors extends HandlerError permits GetTodoItemErrors.InvalidUUID, GetTodoItemErrors.TodoItemNotFound {

    record InvalidUUID() implements GetTodoItemErrors {}
    record TodoItemNotFound() implements GetTodoItemErrors {}

}
