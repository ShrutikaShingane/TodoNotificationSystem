package com.example.todo.strategy;

import com.example.todo.observer.TodoEvent;

public class LoggingNotificationStrategy implements NotificationStrategy {
    @Override public void send(TodoEvent event) {
        System.out.printf("[STRATEGY: LOG] %s - Todo '%s' was %s%n",
                event.occurredAt(), event.todo().getTitle(), event.type().name().toLowerCase());
    }
}
