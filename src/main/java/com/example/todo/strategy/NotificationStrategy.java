package com.example.todo.strategy;

import com.example.todo.observer.TodoEvent;

@FunctionalInterface
public interface NotificationStrategy {
    void send(TodoEvent event);
}
