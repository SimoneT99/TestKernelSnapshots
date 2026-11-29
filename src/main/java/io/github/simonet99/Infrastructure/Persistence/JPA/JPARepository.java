package io.github.simonet99.Infrastructure.Persistence.JPA;

import io.github.simonet99.Infrastructure.Persistence.JPA.Events.DomainEventRecord;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventMapper;
import io.github.simonet99.Infrastructure.Persistence.JPA.Events.IDomainEventRegistry;
import io.github.simonet99.Infrastructure.Persistence.RepositoryError;
import io.github.simonet99.error.DomainNone;
import io.github.simonet99.error.DomainResult;
import io.github.simonet99.event.IDomainEvent;
import io.github.simonet99.model.AggregateId;
import io.github.simonet99.model.BaseAggregate;
import io.github.simonet99.persistence.Repository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.*;

import java.util.Objects;
import java.util.Optional;

public final class JPARepository<TAggregate extends BaseAggregate<TAggregateId>, TAggregateId extends AggregateId<?>, TRecordID,
        TRecord extends BaseRecord<TRecordID>> implements Repository<TAggregate, TAggregateId, RepositoryError> {

    public JPARepository(
            Class<TRecord> recordClass,
            IMapper<TAggregate, TRecord> mapper,
            IIdMapper<TAggregateId, TRecordID> idMapper,
            IDomainEventRegistry eventRegistry,
            EntityManager persistenceContext) {
        this.recordClass = Objects.requireNonNull(recordClass);
        this.mapper = Objects.requireNonNull(mapper);
        this.persistenceContext = Objects.requireNonNull(persistenceContext);
        this.eventRegistry = Objects.requireNonNull(eventRegistry);
        this.idMapper = Objects.requireNonNull(idMapper);
    }

    private final Class<TRecord> recordClass;
    private final IMapper<TAggregate, TRecord> mapper;
    private final IIdMapper<TAggregateId, TRecordID> idMapper;
    private final IDomainEventRegistry eventRegistry;
    private final EntityManager persistenceContext;

    @Override
    public Optional<TAggregate> findById(TAggregateId tAggregateId) {
        Objects.requireNonNull(tAggregateId);
        TRecordID recordID = this.idMapper.toRecordID(tAggregateId);
        TRecord record = this.persistenceContext.find(recordClass, recordID);
        if (record == null) {
            return Optional.empty();
        }
        return Optional.of(Objects.requireNonNull(mapper.fromRecord(record)));
    }

    @Override
    public DomainResult<DomainNone, RepositoryError> save(TAggregate tAggregate) {

        //Saving the aggregates
        Objects.requireNonNull(tAggregate);
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            throw new IllegalStateException("Saving an aggregate requires an active transaction");
        }
        TRecord record = Objects.requireNonNull(mapper.toRecord(tAggregate));
        persistenceContext.merge(record);

        try{
            for (IDomainEvent<?> domainEvent : tAggregate.getDomainEvents()) {
                IDomainEventMapper<IDomainEvent<?>> domainEventMapper = this.eventRegistry.byClass(domainEvent.getClass());
                DomainEventRecord domainEventRecord = domainEventMapper.toEventRecord(domainEvent);
                persistenceContext.merge(domainEventRecord);
            }
        }catch (Exception exception){
            //TODO: handle this better because this implementation can lose events if the transaction fails
            throw new PersistenceException("Failed persitence of the events");
        }
        //Clearing the events
        tAggregate.clearEvents();

        return DomainResult.ok(DomainNone.INSTANCE);
    }
}
