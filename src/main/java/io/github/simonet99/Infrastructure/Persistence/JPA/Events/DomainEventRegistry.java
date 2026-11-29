package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;
import java.util.Map;
import java.util.Objects;

public final class DomainEventRegistry implements IDomainEventRegistry {

    private final Map<Class<? extends IDomainEvent<?>>, IDomainEventMapper<? extends IDomainEvent<?>>> mappersByClass;
    private final Map<String, IDomainEventMapper<? extends IDomainEvent<?>>> mappersByCode;

    public DomainEventRegistry(
            Map<String, IDomainEventMapper<? extends IDomainEvent<?>>> mapperCodeMap,
            Map<Class<? extends IDomainEvent<?>>, IDomainEventMapper<? extends IDomainEvent<?>>> mapperClassMap
    ) {
        this.mappersByCode = Objects.requireNonNull(mapperCodeMap);
        this.mappersByClass = Objects.requireNonNull(mapperClassMap);
    }

    @Override
    @SuppressWarnings("unchecked")
    public IDomainEventMapper<IDomainEvent<?>> byClass(Class<?> eventClass) {
        IDomainEventMapper<? extends IDomainEvent<?>> mapper = mappersByClass.get(eventClass);
        if (mapper == null) throw new IllegalStateException("No domain event mapper registered for class " + eventClass.getName());
        return (IDomainEventMapper<IDomainEvent<?>>) mapper;
    }

    @Override
    @SuppressWarnings("unchecked")
    public IDomainEventMapper<IDomainEvent<?>> byCode(String eventCode) {
        IDomainEventMapper<? extends IDomainEvent<?>> mapper = mappersByCode.get(eventCode);
        if (mapper == null) {
            throw new IllegalStateException("No domain event mapper registered for code " + eventCode);
        }
        return (IDomainEventMapper<IDomainEvent<?>>) mapper;
    }
}
