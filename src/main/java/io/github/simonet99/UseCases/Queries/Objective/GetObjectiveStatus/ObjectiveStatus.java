package io.github.simonet99.UseCases.Queries.Objective.GetObjectiveStatus;

import io.github.simonet99.Domain.Objective.ObjectiveId;
import io.github.simonet99.UseCases.Queries.Objective.Dtos.ObjectiveStatusDto;
import io.github.simonet99.ports.inbound.HandlerResult;
import io.github.simonet99.ports.inbound.QueryHandler;
import io.github.simonet99.ports.outbound.IDataLoader;

import java.util.List;
import java.util.Objects;

public final class ObjectiveStatus implements QueryHandler<ObjectiveStatusQuery, ObjectiveStatusDto, ObjectiveStatusError> {

    private final IDataLoader<ObjectiveStatusDto, ObjectiveStatusDataQuery> objectiveStatusDataLoader;

    public ObjectiveStatus(IDataLoader<ObjectiveStatusDto, ObjectiveStatusDataQuery> objectiveStatusDataLoader){
        this.objectiveStatusDataLoader = Objects.requireNonNull(objectiveStatusDataLoader);
    }

    @Override
    public HandlerResult<ObjectiveStatusDto, ObjectiveStatusError> handle(ObjectiveStatusQuery objectiveStatusQuery) {

        assert Objects.nonNull(objectiveStatusQuery);

        ObjectiveId objectiveId;

        try{
            objectiveId = new ObjectiveId(objectiveStatusQuery.objectiveId());
        }catch (
                Exception e
        ){
            return HandlerResult.err(new ObjectiveStatusError.InvalidUUID());
        }


        List<ObjectiveStatusDto> result = objectiveStatusDataLoader.load(
                new ObjectiveStatusDataQuery(objectiveId)
        );

        if (result.isEmpty()) {
            return HandlerResult.err(new ObjectiveStatusError.ObjectiveNotFound());
        }

        return HandlerResult.ok(result.get(0));
    }
}
