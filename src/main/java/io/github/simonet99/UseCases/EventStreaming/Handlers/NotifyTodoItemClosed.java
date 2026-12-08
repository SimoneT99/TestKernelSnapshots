package io.github.simonet99.UseCases.EventStreaming.Handlers;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.event.IEventHandler;

public class TodoItemClosedIntegrationEventHandler implements IEventHandler<TodoItemClosed> {

    private String queuePort;

    public TodoItemClosedIntegrationEventHandler(String queuePort){
        this.queuePort = queuePort;
    }

    @Override
    public void handle(TodoItemClosed todoItemClosed) {
        //TodoIngegrationEvent integrationEvnet = TodoIngegrationEvent.FromDomainEvent(todoItemClosed)
        //this.queuePort(TodoItemClosedIntegrationEvent)
    }
}
