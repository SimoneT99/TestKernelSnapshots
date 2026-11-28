package io.github.simonet99.Infrastructure.Persistence.JPA;

import io.github.simonet99.model.AggregateId;

public interface IIdMapper<TAggregateId extends AggregateId<?>, TRecordId> {

    TRecordId toRecordID(TAggregateId aggregateId);
    TAggregateId fromRecordID(TRecordId aggregateId);

}
