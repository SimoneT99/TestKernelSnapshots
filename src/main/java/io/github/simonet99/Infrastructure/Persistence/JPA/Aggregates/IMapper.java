package io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates;
import io.github.simonet99.model.BaseAggregate;

public interface IMapper<TAggregate extends BaseAggregate<?>, TRecord> {
    public TRecord toRecord(TAggregate aggregate);
    public TAggregate fromRecord(TRecord record);
}
