package io.github.simonet99.Infrastructure.Persistence.JPA.Objective;

import io.github.simonet99.Domain.Objective.ObjectiveId;
import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemId;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.IIdMapper;

import java.util.Objects;
import java.util.UUID;

public final class ObjectiveIdMapper implements IIdMapper<ObjectiveId, UUID> {

    @Override
    public UUID toRecordID(ObjectiveId aggregateId) {
        assert Objects.nonNull(aggregateId);
        return aggregateId.value();
    }

    @Override
    public ObjectiveId fromRecordID(UUID aggregateId) {
        assert Objects.nonNull(aggregateId);
        return new ObjectiveId(aggregateId);
    }
}
