package io.github.simonet99.Infrastructure.Persistence.JPA.Objective;
import io.github.simonet99.Infrastructure.Persistence.JPA.Aggregates.BaseRecord;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "objective")
public class ObjectiveRecord extends BaseRecord<UUID> {

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "objective_aggregates", joinColumns = @JoinColumn(name = "objective_id"))
    @Column(name = "aggregate_id", nullable = false)
    private List<UUID> aggregates = new ArrayList<>();

    protected ObjectiveRecord() {
        super();
    }

    public ObjectiveRecord(UUID id, List<UUID> aggregates) {
        super(id);
        this.aggregates = new ArrayList<>(Objects.requireNonNull(aggregates));
    }

    public List<UUID> getAggregates() {
        return aggregates;
    }
}