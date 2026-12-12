package io.github.simonet99.Domain.TodoItem;

import io.github.simonet99.error.DomainError;

public sealed interface TodoItemDomainError extends DomainError
        permits TodoItemDomainError.AlreadyClosed,
                TodoItemDomainError.AlreadyOpen,
                TodoItemDomainError.CannotDeleteClosedItem,
                TodoItemDomainError.CannotCloseDeletedItem{

    record AlreadyClosed() implements TodoItemDomainError {}
    record AlreadyOpen() implements TodoItemDomainError {}
    record CannotDeleteClosedItem() implements TodoItemDomainError {}
    record CannotCloseDeletedItem() implements TodoItemDomainError {}
}