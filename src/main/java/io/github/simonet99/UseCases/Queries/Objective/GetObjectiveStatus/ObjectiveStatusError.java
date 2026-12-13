package io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface ObjectiveStatusError extends HandlerError
        permits ObjectiveStatusError.ObjectiveNotFound,
        ObjectiveStatusError.InvalidUUID{

    record ObjectiveNotFound() implements ObjectiveStatusError {}
    record InvalidUUID() implements ObjectiveStatusError {}

}
