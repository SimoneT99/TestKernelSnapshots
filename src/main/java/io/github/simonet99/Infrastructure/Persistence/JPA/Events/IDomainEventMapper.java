package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;

public interface IDomainEventMapper<TDomainEvent extends IDomainEvent<?>>{
    public TDomainEvent fromEventRecord(DomainEventRecord eventRecord);
    public DomainEventRecord toEventRecord(TDomainEvent event);
}
