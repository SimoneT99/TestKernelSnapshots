package io.github.simonet99.UseCases.Commands.Objective.RemoveTodoItem;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface RemoveTodoItemErrors extends HandlerError
        permits RemoveTodoItemErrors.ObjectiveNotFound, RemoveTodoItemErrors.TodoItemNotFound,
                RemoveTodoItemErrors.TodoItemAlreadyInObjective, RemoveTodoItemErrors.TodoItemNotInObjective {
    record ObjectiveNotFound() implements RemoveTodoItemErrors {}
    record TodoItemNotFound() implements RemoveTodoItemErrors {}
    record TodoItemAlreadyInObjective() implements RemoveTodoItemErrors {}
    record TodoItemNotInObjective() implements RemoveTodoItemErrors {}
}
