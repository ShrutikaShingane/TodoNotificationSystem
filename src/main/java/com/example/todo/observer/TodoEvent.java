package com.example.todo.observer;

import com.example.todo.model.Todo;
import java.time.LocalDateTime;

public record TodoEvent(Type type, Todo todo, LocalDateTime occurredAt) {
    public enum Type { CREATED, UPDATED, DELETED }

    public TodoEvent(Type type, Todo todo) {
        this(type, todo, LocalDateTime.now());
    }
}
