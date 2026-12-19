package com.example.todo.observer;

@FunctionalInterface
public interface TodoObserver {
    void onTodoChanged(TodoEvent event);
}
