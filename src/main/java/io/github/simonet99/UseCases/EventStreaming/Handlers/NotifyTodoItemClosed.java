package io.github.simonet99.UseCases.EventStreaming.Handlers;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.UseCases.EventStreaming.Events.TodoItemClosedV1;
import io.github.simonet99.event.IEventHandler;

public class NotifyTodoItemClosed implements IEventHandler<TodoItemClosed> {

    private String queuePort;

    public NotifyTodoItemClosed(String queuePort){
        this.queuePort = queuePort;
    }

    @Override
    public void handle(TodoItemClosed todoItemClosed) {
        TodoItemClosedV1 integrationEvent = new TodoItemClosedV1(
                todoItemClosed.eventId().value(),
                todoItemClosed.occurredAt()
        );
        System.out.println(integrationEvent.toString());
    }
}
