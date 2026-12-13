package io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus;

import io.github.simonet99.Domain.Objective.ObjectiveId;
import io.github.simonet99.ports.outbound.IDataQuery;

public record ObjectiveStatusDataQuery(
    ObjectiveId objectiveId
) implements IDataQuery {
    public ObjectiveStatusDataQuery{
        if(objectiveId == null){
            throw new IllegalArgumentException();
        }
    }

}
