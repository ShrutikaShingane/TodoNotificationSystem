package com.example.todo.observer;

public class LoggingObserver implements TodoObserver {
    @Override public void onTodoChanged(TodoEvent event) {
        System.out.printf("[LOG] %s | %s | %s%n",
                event.occurredAt(), event.type(), event.todo());
    }
}
