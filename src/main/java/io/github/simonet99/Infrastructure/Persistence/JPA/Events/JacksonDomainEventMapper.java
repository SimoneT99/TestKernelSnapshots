package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.util.Objects;

public final class JacksonDomainEventMapper<TDomainEvent extends IDomainEvent<?>> implements IDomainEventMapper<TDomainEvent> {

    private final Class<TDomainEvent> domainEventClass;
    private final ObjectMapper objectMapper;

    public JacksonDomainEventMapper(Class<TDomainEvent> domainEventClass, ObjectMapper objectMapper){
        this.domainEventClass = Objects.requireNonNull(domainEventClass);
        this.objectMapper = Objects.requireNonNull(objectMapper);
    }

    @Override
    public TDomainEvent fromEventRecord(DomainEventRecord eventRecord) {
        Objects.requireNonNull(eventRecord);
        if (!domainEventClass.getSimpleName().equals(eventRecord.getEventCode())) {
            throw new IllegalArgumentException("Unexpected event code: " + eventRecord.getEventCode());
        }

        final TDomainEvent event;
        try {
            event = objectMapper.readValue(eventRecord.getPayload(), domainEventClass);
        } catch (JacksonException exception) {
            throw new IllegalArgumentException("Failed to deserialize event " + domainEventClass.getName(), exception);
        }
        if (event == null || event.eventId() == null || !eventRecord.getId().equals(event.eventId().value())) {
            throw new IllegalArgumentException("Event ID does not match the record ID");
        }
        return event;
    }

    @Override
    public DomainEventRecord toEventRecord(TDomainEvent event) {
        Objects.requireNonNull(event);
        try {
            return new DomainEventRecord(
                    event.eventId().value(),
                    domainEventClass.getSimpleName(),
                    objectMapper.writeValueAsString(event)
            );
        } catch (JacksonException exception) {
            throw new IllegalStateException("Failed to serialize event " + domainEventClass.getName(), exception);
        }
    }
}
