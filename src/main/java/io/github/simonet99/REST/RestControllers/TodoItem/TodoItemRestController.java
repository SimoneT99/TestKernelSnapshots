package io.github.simonet99.REST.RestControllers.TodoItem;
import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItemCommand;
import io.github.simonet99.UseCases.Commands.TodoItem.CloseTodoItem.CloseTodoItemErrors;
import io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem.CreateTodoItemCommand;
import io.github.simonet99.UseCases.Commands.TodoItem.CreateTodoItem.CreateTodoItemErrors;
import io.github.simonet99.UseCases.Commands.TodoItem.DeleteTodoItem.DeleteTodoItemCommand;
import io.github.simonet99.UseCases.Commands.TodoItem.DeleteTodoItem.DeleteTodoItemErrors;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemErrors;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItem.GetTodoItemQuery;
import io.github.simonet99.UseCases.Queries.TodoItem.Dtos.TodoItemDto;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems.GetTodoItemsErrors;
import io.github.simonet99.UseCases.Queries.TodoItem.GetTodoItems.GetTodoItemsQuery;
import io.github.simonet99.ports.inbound.CommandHandler;
import io.github.simonet99.ports.inbound.HandlerNone;
import io.github.simonet99.ports.inbound.QueryHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("todo-items")
public class TodoItemRestController {

    private final CommandHandler<CreateTodoItemCommand, UUID, CreateTodoItemErrors> createCommandHandler;
    private final CommandHandler<CloseTodoItemCommand, HandlerNone, CloseTodoItemErrors> closeTodoItemCommandHandler;
    private final QueryHandler<GetTodoItemQuery, TodoItemDto, GetTodoItemErrors> getTodoItemQueryHandler;
    private final QueryHandler<GetTodoItemsQuery, List<TodoItemDto>, GetTodoItemsErrors> getTodoItemsQueryHandler;
    private final CommandHandler<DeleteTodoItemCommand, HandlerNone, DeleteTodoItemErrors> deleteTodoItemCommandHanlder;

    public TodoItemRestController(
            CommandHandler<CreateTodoItemCommand, UUID, CreateTodoItemErrors> createCommandHandler,
            CommandHandler<CloseTodoItemCommand, HandlerNone, CloseTodoItemErrors> closeTodoItemCommandHandler,
            QueryHandler<GetTodoItemQuery, TodoItemDto, GetTodoItemErrors> getTodoItemQueryHandler,
            QueryHandler<GetTodoItemsQuery, List<TodoItemDto>, GetTodoItemsErrors> getTodoItemsQueryHandler,
            CommandHandler<DeleteTodoItemCommand, HandlerNone, DeleteTodoItemErrors> deleteTodoItemCommandHanlder) {
        this.createCommandHandler = Objects.requireNonNull(createCommandHandler);
        this.closeTodoItemCommandHandler = Objects.requireNonNull(closeTodoItemCommandHandler);
        this.getTodoItemQueryHandler = Objects.requireNonNull(getTodoItemQueryHandler);
        this.getTodoItemsQueryHandler = Objects.requireNonNull(getTodoItemsQueryHandler);
        this.deleteTodoItemCommandHanlder = Objects.requireNonNull(deleteTodoItemCommandHanlder);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @Transactional
    public ResponseEntity<?> create(@RequestBody CreateTodoItemRequest request) {
        CreateTodoItemCommand command;
        
        try {
            command = new CreateTodoItemCommand(request.label());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

        return createCommandHandler.handle(command).fold(
                id -> ResponseEntity.status(HttpStatus.CREATED).body((Object) id),
                error -> ResponseEntity.badRequest().body((Object) "Invalid label"));
    }

    @PostMapping("/{id}/close")
    @Transactional
    public ResponseEntity<?> close(@PathVariable UUID id) {
        return closeTodoItemCommandHandler.handle(new CloseTodoItemCommand(id)).fold(
                ok -> ResponseEntity.noContent().build(),
                error -> {
                    if (error instanceof CloseTodoItemErrors.TodoItemNotFound) {
                        return ResponseEntity.notFound().build();
                    }
                    if (error instanceof CloseTodoItemErrors.TodoItemAlreadyClosed) {
                        return ResponseEntity.status(HttpStatus.CONFLICT).build();
                    }
                    if (error instanceof CloseTodoItemErrors.TodoItemAlreadyDeleted) {
                        return ResponseEntity.status(HttpStatus.CONFLICT).build();
                    }
                    return ResponseEntity.badRequest().build();
                });
    }


    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<?> get(@PathVariable UUID id) {
        return getTodoItemQueryHandler.handle(new GetTodoItemQuery(id)).fold(
                dto -> ResponseEntity.ok((Object) dto),
                error -> {
                    if (error instanceof GetTodoItemErrors.TodoItemNotFound) {
                        return ResponseEntity.notFound().build();
                    }
                    return ResponseEntity.badRequest().build();
                });
    }


    @GetMapping("/")
    @Transactional
    public ResponseEntity<?> get() {
        return getTodoItemsQueryHandler.handle(new GetTodoItemsQuery()).fold(
                dto -> ResponseEntity.ok((Object) dto),
                error -> {
                    return ResponseEntity.badRequest().build();
                });
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        return deleteTodoItemCommandHanlder.handle(new DeleteTodoItemCommand(id)).fold(
                ok -> ResponseEntity.noContent().build(),
                error -> {
                    if (error instanceof DeleteTodoItemErrors.TodoItemNotFound) {
                        return ResponseEntity.notFound().build();
                    }
                    if (error instanceof DeleteTodoItemErrors.TodoItemAlreadyClosed) {
                        return ResponseEntity.status(HttpStatus.CONFLICT).build();
                    }
                    return ResponseEntity.badRequest().build();
                });
    }
}