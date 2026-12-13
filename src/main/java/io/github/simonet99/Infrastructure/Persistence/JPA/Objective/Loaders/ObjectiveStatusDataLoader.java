package io.github.simonet99.Infrastructure.Persistence.JPA.Objective.Loaders;

import io.github.simonet99.Domain.TodoItem.ValueObjects.TodoItemState;
import io.github.simonet99.Infrastructure.Persistence.JPA.Objective.ObjectiveRecord;
import io.github.simonet99.UseCases.Queries.Objective.Dtos.ObjectiveStatusDto;
import io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus.ObjectiveStatusDataQuery;
import io.github.simonet99.ports.outbound.IDataLoader;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public final class ObjectiveStatusDataLoader implements IDataLoader<ObjectiveStatusDto, ObjectiveStatusDataQuery> {

    private final EntityManager persistenceContext;

    public ObjectiveStatusDataLoader(EntityManager persistenceContext) {
        this.persistenceContext = Objects.requireNonNull(persistenceContext);
    }

    @Override
    public List<ObjectiveStatusDto> load(ObjectiveStatusDataQuery query) {
        UUID objectiveId = query.objectiveId().value();

        ObjectiveRecord objective = persistenceContext.find(ObjectiveRecord.class, objectiveId);
        if (objective == null) {
            return List.of();
        }

        List<UUID> todoItemIds = objective.getAggregates();
        if (todoItemIds.isEmpty()) {
            return List.of(new ObjectiveStatusDto(objectiveId, 0, 0));
        }

        long total = persistenceContext
                .createQuery("select count(t) from TodoItemRecord t where t.id in :ids", Long.class)
                .setParameter("ids", todoItemIds)
                .getSingleResult();

        long closed = persistenceContext
                .createQuery("select count(t) from TodoItemRecord t where t.id in :ids and t.state = :state",
                        Long.class)
                .setParameter("ids", todoItemIds)
                .setParameter("state", TodoItemState.CLOSED.name())
                .getSingleResult();

        return List.of(new ObjectiveStatusDto(objectiveId, total, closed));
    }
}
