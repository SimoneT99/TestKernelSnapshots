package io.github.simonet99.Infrastructure.Persistence.JPA.Objective;

import io.github.simonet99.Domain.Objective.Objective;
import io.github.simonet99.Domain.Objective.ObjectiveId;
import io.github.simonet99.Domain.Objective.ObjectiveSnapshot;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IMapper;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class ObjectiveMapper implements IMapper<Objective, ObjectiveRecord> {

    private final IIdMapper<ObjectiveId, UUID> objectiveIdMapper;
    private final IIdMapper<TodoItemId, UUID> todoItemIdMapper;

    public ObjectiveMapper(
            IIdMapper<ObjectiveId, UUID> objectiveIdMapper,
            IIdMapper<TodoItemId, UUID> todoItemIdMapper) {
        this.objectiveIdMapper = Objects.requireNonNull(objectiveIdMapper);
        this.todoItemIdMapper = Objects.requireNonNull(todoItemIdMapper);
    }

    @Override
    public ObjectiveRecord toRecord(Objective aggregate) {
        Objects.requireNonNull(aggregate);
        ObjectiveSnapshot snapshot = aggregate.buildSnapshot();
        List<UUID> todoItemIds = snapshot.todoItemIDS().stream()
                .map(todoItemIdMapper::toRecordID)
                .toList();
        return new ObjectiveRecord(objectiveIdMapper.toRecordID(snapshot.objectiveId()), todoItemIds);
    }

    @Override
    public Objective fromRecord(ObjectiveRecord objectiveRecord) {
        Objects.requireNonNull(objectiveRecord);
        List<TodoItemId> todoItemIds = objectiveRecord.getAggregates().stream()
                .map(todoItemIdMapper::fromRecordID)
                .toList();
        return Objective.restore(new ObjectiveSnapshot(
                objectiveIdMapper.fromRecordID(objectiveRecord.getId()),
                todoItemIds));
    }
}
