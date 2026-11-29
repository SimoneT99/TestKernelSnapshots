package io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class BaseRecord<TId> {

    protected BaseRecord() {
    }

    protected BaseRecord(TId id) {
        this.id = id;
    }

    @Id
    protected TId id;

    public TId getId() {
        return id;
    }
}
