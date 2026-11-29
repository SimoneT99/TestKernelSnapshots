package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public final class DomainEventRegistry implements IDomainEventRegistry {

    private final Map<Class<?>, IDomainEventMapper<?>> mappersByClass = new HashMap<>();
    private final Map<String, IDomainEventMapper<?>> mappersByCode = new HashMap<>();

    public DomainEventRegistry(List<IDomainEventMapper<?>> eventMappers) {
        eventMappers.forEach(this::register);
    }

    private void register(IDomainEventMapper<?> mapper) {
        if (mappersByClass.putIfAbsent(mapper.getEventClass(), mapper) != null) {
            throw new IllegalStateException("Duplicate domain event mapper for class " + mapper.getEventClass().getName());
        }
        if (mappersByCode.putIfAbsent(mapper.getEventCode(), mapper) != null) {
            throw new IllegalStateException("Duplicate domain event mapper for code " + mapper.getEventCode());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public IDomainEventMapper<IDomainEvent<?>> byClass(Class<?> eventClass) {
        IDomainEventMapper<?> mapper = mappersByClass.get(eventClass);
        if (mapper == null) throw new IllegalStateException("No domain event mapper registered for class " + eventClass.getName());
        return (IDomainEventMapper<IDomainEvent<?>>) mapper;
    }

    @Override
    @SuppressWarnings("unchecked")
    public IDomainEventMapper<IDomainEvent<?>> byCode(String eventCode) {
        IDomainEventMapper<?> mapper = mappersByCode.get(eventCode);
        if (mapper == null) {
            throw new IllegalStateException("No domain event mapper registered for code " + eventCode);
        }
        return (IDomainEventMapper<IDomainEvent<?>>) mapper;
    }
}
