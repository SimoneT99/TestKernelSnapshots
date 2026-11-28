package io.github.simonet99.Infrastructure.Persistence.JPA.TodoItem.Loaders;

import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems.GetTodoItemDataQuery;
import io.github.simonet99.ports.outbound.IDataLoader;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Objects;


public final class GetTodoItemsDataLoader implements IDataLoader<TodoItemDto, GetTodoItemDataQuery> {

    private final EntityManager persistenceContext;

    public GetTodoItemsDataLoader(
            EntityManager persistenceContext) {
        this.persistenceContext = Objects.requireNonNull(persistenceContext);
    }
    
    @Override
    public List<TodoItemDto> load(GetTodoItemDataQuery getTodoItemDataQuery) {
        return persistenceContext
                .createQuery(
                        "select new io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto(t.label, t.state) "
                                + "from TodoItemRecord t",
                        TodoItemDto.class)
                .getResultList();
    }
}
