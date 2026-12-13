package io.github.simonet99.UseCases.Queries.Objective.Dtos;

import java.util.UUID;

public record ObjectiveStatusDto(
        UUID objectiveId,
        long totalTodoItems,
        long closedTodoItems
) {
    public ObjectiveStatusDto {
        if (objectiveId == null) {
            throw new IllegalArgumentException("Objective id cannot be null");
        }
        if (totalTodoItems < 0 || closedTodoItems < 0 || closedTodoItems > totalTodoItems) {
            throw new IllegalArgumentException("Invalid todo item counters");
        }
    }

    public boolean completed() {
        return totalTodoItems > 0 && closedTodoItems == totalTodoItems;
    }
}
