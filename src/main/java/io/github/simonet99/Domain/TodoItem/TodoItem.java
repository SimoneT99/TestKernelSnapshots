package io.github.simonet99.Domain.TodoItem;

import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.model.BaseAggregate;

import java.util.Objects;

public class TodoItem extends BaseAggregate<TodoItemId> {

    private TodoItemLabel todoItemLabel;
    private TodoItemState todoItemState;

    public TodoItemLabel getTodoItemLabel() {
        return todoItemLabel;
    }

    public TodoItemState getTodoItemState() {
        return todoItemState;
    }

    public TodoItem(TodoItemId id, TodoItemLabel todoItemLabel) {
        super(id);
        this.todoItemLabel = Objects.requireNonNull(todoItemLabel);
        this.todoItemState = TodoItemState.OPEN;
    }

    public DomainResult<DomainNone, TodoItemDomainError> closeItem(){
        if (this.todoItemState == TodoItemState.CLOSED){
            return DomainResult.err(new TodoItemDomainError.AlreadyClosed());
        }
        this.todoItemState = TodoItemState.CLOSED;
        return DomainResult.ok(DomainNone.INSTANCE);
    }


}
