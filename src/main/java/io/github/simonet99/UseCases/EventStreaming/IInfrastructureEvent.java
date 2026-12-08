package io.github.simonet99.UseCases.EventSteraming;

import io.github.simonet99.event.EventId;

import java.time.Instant;

public interface IInfrastructureEvent {
    EventId eventId();
    Instant occurredAt();
}
