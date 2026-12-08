package io.github.simonet99.UseCases.EventStreaming;

import java.time.Instant;
import java.util.UUID;

public interface IInfrastructureEvent {
    UUID eventId();
    Instant occurredAt();
}
