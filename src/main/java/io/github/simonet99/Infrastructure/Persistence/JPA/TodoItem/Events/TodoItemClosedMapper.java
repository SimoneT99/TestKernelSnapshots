package io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.Events;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.DomainEventRecord;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventMapper;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.event.EventId;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Component
public final class TodoItemClosedMapper implements IDomainEventMapper<TodoItemClosed> {

    private static final String PAYLOAD_SEPARATOR = ";";

    @Override
    public TodoItemClosed fromEventRecord(DomainEventRecord eventRecord) {
        Objects.requireNonNull(eventRecord);

        // Payload format: <aggregateId>;<occurredAt ISO-8601>
        String[] parts = eventRecord.getPayload().split(PAYLOAD_SEPARATOR, 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid TodoItemClosed payload: " + eventRecord.getPayload());
        }

        return new TodoItemClosed(
                new EventId(eventRecord.getId()),
                new TodoItemId(UUID.fromString(parts[0])),
                Instant.parse(parts[1])
        );
    }

    @Override
    public DomainEventRecord toEventRecord(TodoItemClosed event) {
        Objects.requireNonNull(event);

        return new DomainEventRecord(
                event.eventId().value(),
                getEventCode(),
                event.aggregateId().value() + PAYLOAD_SEPARATOR + event.occurredAt()
        );
    }

    @Override
    public Class<TodoItemClosed> getEventClass() {
        return TodoItemClosed.class;
    }

    @Override
    public String getEventCode() {
        return "TodoItemClosed";
    }
}
