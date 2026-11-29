package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;

public interface IDomainEventRegistry {
    IDomainEventMapper<IDomainEvent<?>> byClass(Class<?> eventClass);
    IDomainEventMapper<IDomainEvent<?>> byCode(String eventCode);
}
