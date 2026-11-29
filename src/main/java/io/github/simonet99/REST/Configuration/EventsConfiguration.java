package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemCreated;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.DomainEventRegistry;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventRegistry;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.JacksonDomainEventMapper;
import io.github.simonet99.event.IDomainEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class EventsConfiguration {

    private final Map<String, Class<? extends IDomainEvent<?>>> eventsMap = Map.of(
            "CloseItemEvent", TodoItemClosed.class,
            "TodoItemCreated", TodoItemCreated.class
    );



    @Bean
    public IDomainEventRegistry domainEventRegistry(ObjectMapper objectMapper){

        Map<String, IDomainEventMapper<? extends IDomainEvent<?>>> mappersByCode = new HashMap<>();
        Map<Class<? extends IDomainEvent<?>>, IDomainEventMapper<? extends IDomainEvent<?>>> mappersByClass = new HashMap<>();

        eventsMap.forEach((code, eventClass) -> {

            IDomainEventMapper<? extends IDomainEvent<?>> mapper = new JacksonDomainEventMapper<>(eventClass, objectMapper);

            if (mappersByClass.putIfAbsent(eventClass, mapper) != null) {
                throw new IllegalStateException("Duplicate domain event class: " + eventClass.getName());
            }

            mappersByCode.put(code, mapper);
        });

        return new DomainEventRegistry(mappersByCode, mappersByClass);
    }

}
