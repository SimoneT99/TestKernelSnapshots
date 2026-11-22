package io.github.simonet99.Domain.TodoItem;

public record TodoItemLabel(String todoItemLabel) {

     public TodoItemLabel{
         if (todoItemLabel == null || todoItemLabel.equals("")){
             throw new IllegalArgumentException("Label cannot be null or empty");
         }
     }

}
