package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.DomainEventRecord;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventRegistry;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EventsConfigurationTest {

    @Test
    void registersOneMapperUnderItsCodeAndClass() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.registerBean(ObjectMapper.class, () -> JsonMapper.builder().build());
            context.register(EventsConfiguration.class);
            context.refresh();

            IDomainEventRegistry registry = context.getBean(IDomainEventRegistry.class);
            TodoItemClosed event = TodoItemClosed.fromTodoItemId(new TodoItemId(UUID.randomUUID()));
            DomainEventRecord record = registry.byClass(TodoItemClosed.class).toEventRecord(event);

            assertEquals("CloseItemEvent", record.getEventCode());
            assertSame(registry.byClass(TodoItemClosed.class), registry.byCode("CloseItemEvent"));
            assertEquals(event, registry.byCode(record.getEventCode()).fromEventRecord(record));
            assertThrows(IllegalStateException.class, () -> registry.byCode("unknown"));
        }
    }
}
