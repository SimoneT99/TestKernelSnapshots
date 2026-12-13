package io.github.simonet99.Domain.Objective;

import io.github.simonet99.model.AggregateId;

import java.util.UUID;

public record ObjectiveId(UUID value) implements AggregateId<UUID> {

    public ObjectiveId{
        if(value == null){
            throw new IllegalArgumentException("The id cannot be null");
        }
    }

    @Override
    public UUID value() {
        return value;
    }
}
