package io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem;
import io.github.simonet99.ports.inbound.Query;

import java.util.UUID;

public record GetTodoItemQuery(UUID todoItemId) implements Query {

}
