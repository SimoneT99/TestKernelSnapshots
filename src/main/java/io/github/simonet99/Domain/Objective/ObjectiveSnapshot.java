package io.github.simonet99.Domain.Objective;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;

import java.util.List;

public record ObjectiveSnapshot(
        ObjectiveId objectiveId,
        List<TodoItemId> todoItemIDS
) {

}
