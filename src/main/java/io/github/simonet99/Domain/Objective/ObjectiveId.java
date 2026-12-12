package io.github.simonet99.Domain.Objective;

import io.github.simonet99.model.AggregateId;

import java.util.UUID;

public record ObjectiveId(UUID value) implements AggregateId<UUID> {
    @Override
    public UUID value() {
        return null;
    }
}
