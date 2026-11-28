package io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems;

import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemQuery;
import io.github.simonet99.ports.inbound.HandlerResult;
import io.github.simonet99.ports.inbound.QueryHandler;
import io.github.simonet99.ports.outbound.IDataLoader;

import java.util.List;

public final class GetTodoItemsHandler implements QueryHandler<GetTodoItemsQuery, List<TodoItemDto>, GetTodoItemsErrors> {

    private IDataLoader<TodoItemDto, GetTodoItemDataQuery> dataLoader;

    public GetTodoItemsHandler(IDataLoader<TodoItemDto, GetTodoItemDataQuery> dataLoader) {
        this.dataLoader = dataLoader;
    }

    @Override
    public HandlerResult<List<TodoItemDto>, GetTodoItemsErrors> handle(GetTodoItemsQuery getTodoItemQuery) {
        return HandlerResult.ok(dataLoader.load(new GetTodoItemDataQuery()));
    }
}
