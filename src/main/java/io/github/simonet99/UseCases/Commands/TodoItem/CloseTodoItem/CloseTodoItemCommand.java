package io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem;

import io.github.simonet99.ports.inbound.Command;

import java.util.UUID;

public record CloseTodoItemCommand(UUID todoItemId) implements Command {

    public CloseTodoItemCommand{
        if (todoItemId == null){
            throw new IllegalArgumentException("UUID of the todo item cannot be null");
        }
    }

}