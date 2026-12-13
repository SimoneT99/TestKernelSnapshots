package io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus;

import io.github.simonet99.ports.inbound.Query;

import java.util.UUID;

public record ObjectiveStatusQuery(UUID objectiveId) implements Query {
}
