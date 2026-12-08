package io.github.simonet99.Infrastructure.Events;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.event.IEventHandler;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
class NotifyTodoItemClosedListener {

    private final IEventHandler<TodoItemClosed> handler;

    NotifyTodoItemClosedListener(IEventHandler<TodoItemClosed> notifyTodoItemClosed) {
        this.handler = Objects.requireNonNull(notifyTodoItemClosed);
    }

    @ApplicationModuleListener
    void on(TodoItemClosed event) {
        handler.handle(event);
    }
}
