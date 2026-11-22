package io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem;

import io.github.simonet99.ports.inbound.Command;

public record CreateTodoItemCommand(
        String todoItemLabel
) implements Command {

    public CreateTodoItemCommand{
        if(todoItemLabel == null || todoItemLabel.equals("")){
            throw new IllegalArgumentException("Label cannot be null or empty");
        }
    }

}
