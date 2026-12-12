package io.github.simonet99.Domain.Objective;

import io.github.simonet99.error.DomainError;

public sealed interface ObjectiveDomainError extends DomainError
        permits ObjectiveDomainError.TodoItemAlreadyInObjective,
                ObjectiveDomainError.TodoItemNotPresent{
    record TodoItemAlreadyInObjective() implements ObjectiveDomainError {}
    record TodoItemNotPresent() implements ObjectiveDomainError {}
}