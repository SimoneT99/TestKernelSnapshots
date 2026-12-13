package io.github.simonet99.REST.Configuration;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.UseCases.EventStreaming.Handlers.NotifyTodoItemClosed;
import io.github.simonet99.UseCases.EventStreaming.Handlers.WindowsNotificationHandler;
import io.github.simonet99.event.IEventHandler;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventsConfiguration {

    @Bean
    IEventHandler<TodoItemClosed> notifyTodoItemClosed() {
        return new NotifyTodoItemClosed("stdout");
    }

    @Bean
    IEventHandler<TodoItemClosed> windowsNotificationHandler() {
        return new WindowsNotificationHandler();
    }
}
