package io.github.simonet99.UseCases.Commands.TodoItem.DeleteTodoItem;

import io.github.simonet99.ports.inbound.Command;

import java.util.UUID;

public record DeleteTodoItemCommand(UUID todoItemId) implements Command {

    public DeleteTodoItemCommand{
        if(todoItemId == null){
            throw new IllegalArgumentException("TodoItemId cannot be null");
        }
    }

}
