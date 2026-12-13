package io.github.simonet99.UseCases.Commands.Objective.CreateObjective;

import io.github.simonet99.ports.inbound.HandlerError;

public sealed interface CreateObjectiveErrors extends HandlerError
    permits CreateObjectiveErrors.GenericError{

    record GenericError() implements CreateObjectiveErrors{};
}
