package io.github.simonet99.Infrastructure.Persistence.JPA.Events;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

import java.time.Instant;
import java.time.chrono.IsoChronology;
import java.util.Objects;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.SourceType;
import org.hibernate.type.SqlTypes;

@Entity
public class DomainEventRecord {

    @Id
    protected UUID id;

    public UUID getId() {
        return id;
    }

    public String getEventCode() {
        return eventCode;
    }

    public String getPayload() {
        return payload;
    }

    @Column(name = "eventCode")
    private String eventCode;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "eventPayload")
    private String payload;

    @CreationTimestamp(source = SourceType.VM)
    @Column(name = "createdAt", updatable = false)
    private Instant createdAt;

    @Column(name = "publishedAt", updatable = false)
    private Instant publishedAt;

    protected DomainEventRecord() {
    }

    public DomainEventRecord(
            UUID id,
            String eventCode,
            String payload){
        this.id = Objects.requireNonNull(id);
        this.eventCode = Objects.requireNonNull(eventCode);
        this.payload = Objects.requireNonNull(payload);
    }

}
