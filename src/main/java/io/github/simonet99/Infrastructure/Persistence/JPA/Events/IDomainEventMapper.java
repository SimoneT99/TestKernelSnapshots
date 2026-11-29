package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import io.github.simonet99.event.IDomainEvent;

public interface IDomainEventMapper<TDomainEvent extends IDomainEvent<?>>{

    //TODO, these should be handled in a better way probably...
    public Class<TDomainEvent> getEventClass();
    public String getEventCode();

    public TDomainEvent fromEventRecord(DomainEventRecord eventRecord);
    public DomainEventRecord toEventRecord(TDomainEvent event);
}
