package io.github.simonet99.UseCases.EventStreaming.Events;

import io.github.simonet99.UseCases.EventStreaming.IInfrastructureEvent;

import java.time.Instant;
import java.util.UUID;

public record TodoItemClosedV1(UUID eventId, Instant occurredAt) implements IInfrastructureEvent {

    @Override
    public UUID eventId() {
        return this.eventId;
    }

    @Override
    public Instant occurredAt() {
        return this.occurredAt;
    }
}
