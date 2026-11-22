package io.github.simonet99.Infrastructure.Persistence;

import io.github.simonet99.error.DomainError;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.model.AggregateId;
import io.github.simonet99.model.BaseAggregate;
import io.github.simonet99.persistence.Repository;

import java.util.HashMap;
import java.util.Optional;

public final class InMemoryRepository<TAggregate extends BaseAggregate<TAggregateId>, TAggregateId extends AggregateId<?>> implements Repository<TAggregate, TAggregateId> {

    private final HashMap<TAggregateId, TAggregate> aggregateStorage;

    public InMemoryRepository(){
        this.aggregateStorage = new HashMap<>();
    }

    @Override
    public Optional<TAggregate> findById(TAggregateId tAggregateId) {
        return Optional.ofNullable(this.aggregateStorage.get(tAggregateId));
    }

    @Override
    public DomainResult<DomainNone, DomainError> save(TAggregate tAggregate) {
        this.aggregateStorage.put(tAggregate.getId(), tAggregate);
        return DomainResult.ok(DomainNone.INSTANCE);
    }
}
