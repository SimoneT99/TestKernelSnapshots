package io.github.simonet99.Infrastructure.Events;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.event.IEventHandler;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class WindowsNotificationListerner {
    private final IEventHandler<TodoItemClosed> handler;

    public WindowsNotificationListerner(IEventHandler<TodoItemClosed> windowsNotificationHandler) {
        this.handler = Objects.requireNonNull(windowsNotificationHandler);
    }

    @ApplicationModuleListener
    void on(TodoItemClosed event) {
        handler.handle(event);
    }
}
