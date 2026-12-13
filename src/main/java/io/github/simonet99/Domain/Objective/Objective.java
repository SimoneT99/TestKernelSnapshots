package io.github.simonet99.Domain.Objective;

import io.github.simonet99.Domain.TodoItem.TodoItem;
import io.github.simonet99.Domain.TodoItem.TodoItemSnapshot;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.model.BaseAggregate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Objective extends BaseAggregate<ObjectiveId> {

    //The list of the todo item of this objective
    private List<TodoItemId> todoItemIdList;

    public Objective(ObjectiveId id) {
        super(id);
        this.todoItemIdList = new ArrayList<>();
    }

    public DomainResult<DomainNone, ObjectiveDomainError> addTodoItem(
            TodoItemId todoItemId
    ){
        assert Objects.nonNull(todoItemId);
        if (this.todoItemIdList.contains(todoItemId)){
            return DomainResult.err(new ObjectiveDomainError.TodoItemAlreadyInObjective());
        }
        this.todoItemIdList.add(todoItemId);
        return DomainResult.ok(DomainNone.INSTANCE);
    }

    public DomainResult<DomainNone, ObjectiveDomainError> removeTodoItem(
            TodoItemId todoItemId
    ){
        assert Objects.nonNull(todoItemId);
        if (!this.todoItemIdList.contains(todoItemId)){
            return DomainResult.err(new ObjectiveDomainError.TodoItemNotPresent());
        }
        this.todoItemIdList.remove(todoItemId);
        return DomainResult.ok(DomainNone.INSTANCE);
    }


    /**
     * Support for restoration
     */
    private Objective(ObjectiveSnapshot snapshot) {
        super(Objects.requireNonNull(snapshot).objectiveId());
        this.todoItemIdList = new ArrayList<>(snapshot.todoItemIDS());
    }


    public static Objective restore(ObjectiveSnapshot snapshot) {
        return new Objective(snapshot);
    }

    public ObjectiveSnapshot buildSnapshot() {
        return new ObjectiveSnapshot(
                this.getId(),
                List.copyOf(this.todoItemIdList)
                );
    }

}
