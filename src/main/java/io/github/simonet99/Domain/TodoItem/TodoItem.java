package io.github.simonet99.Domain.TodoItem;

import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemClosed;
import io.github.simonet99.Domain.TodoItem.TodoItemEvents.TodoItemCreated;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemLabel;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemState;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.model.BaseAggregate;

import java.util.Objects;

public final class TodoItem extends BaseAggregate<TodoItemId> {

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
        this.addEvent(TodoItemCreated.fromTodoItemId(this.getId()));
    }

    public DomainResult<DomainNone, TodoItemDomainError> closeItem() {
        if (this.todoItemState == TodoItemState.CLOSED) {
            return DomainResult.err(new TodoItemDomainError.AlreadyClosed());
        }
        if (this.todoItemState == TodoItemState.DELETED){
            return DomainResult.err(new TodoItemDomainError.CannotCloseDeletedItem());
        }
        this.todoItemState = TodoItemState.CLOSED;
        this.addEvent(TodoItemClosed.fromTodoItemId(this.getId()));
        return DomainResult.ok(DomainNone.INSTANCE);
    }

    public DomainResult<DomainNone, TodoItemDomainError> deleteItem(){
        if (this.todoItemState == TodoItemState.CLOSED){
            return DomainResult.err(new TodoItemDomainError.CannotDeleteClosedItem());
        }
        this.todoItemState = TodoItemState.DELETED;
        return DomainResult.ok(DomainNone.INSTANCE);
    }


    /**
     * Support for restoration
     */
    private TodoItem(TodoItemSnapshot snapshot) {
        super(Objects.requireNonNull(snapshot).id());
        this.todoItemLabel = Objects.requireNonNull(snapshot.label());
        this.todoItemState = Objects.requireNonNull(snapshot.state());
    }


    public static TodoItem restore(TodoItemSnapshot snapshot) {
        return new TodoItem(snapshot);
    }

    public TodoItemSnapshot buildSnapshot() {
        return new TodoItemSnapshot(this.getId(), this.todoItemLabel, this.todoItemState);
    }


}
