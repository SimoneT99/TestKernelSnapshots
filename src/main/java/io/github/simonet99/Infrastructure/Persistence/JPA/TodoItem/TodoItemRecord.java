package io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem;

import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.BaseRecord;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "todo_items")
public class TodoItemRecord extends BaseRecord<UUID> {

    @Column(nullable = false)
    private String label;

    @Column(nullable = false)
    private String state;

    protected TodoItemRecord() {
        super();
    }

    public TodoItemRecord(UUID id, String label, String state) {
        super(id);
        this.label = label;
        this.state = state;
    }

    public String getLabel() {
        return label;
    }

    public String getState() {
        return state;
    }
}
