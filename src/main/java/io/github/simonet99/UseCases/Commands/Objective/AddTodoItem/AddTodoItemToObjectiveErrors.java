package io.github.simonet99.UseCases.Commands.Objective.AddTodoItem;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface AddTodoItemToObjectiveErrors extends HandlerError
        permits AddTodoItemToObjectiveErrors.ObjectiveNotFound, AddTodoItemToObjectiveErrors.TodoItemNotFound,
        AddTodoItemToObjectiveErrors.TodoItemAlreadyInObjective, AddTodoItemToObjectiveErrors.TodoItemNotInObjective {
    record ObjectiveNotFound() implements AddTodoItemToObjectiveErrors {}
    record TodoItemNotFound() implements AddTodoItemToObjectiveErrors {}
    record TodoItemAlreadyInObjective() implements AddTodoItemToObjectiveErrors {}
    record TodoItemNotInObjective() implements AddTodoItemToObjectiveErrors {}
}
