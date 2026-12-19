package com.example.todo;

import com.example.todo.observer.EmailObserver;
import com.example.todo.observer.LoggingObserver;
import com.example.todo.service.TodoService;
import com.example.todo.strategy.NotificationPreference;

public class Main {
    public static void main(String[] args) {
        TodoService todoService = new TodoService("user@example.com", NotificationPreference.EMAIL);
        todoService.addObserver(new EmailObserver("user@example.com"));
        todoService.addObserver(new LoggingObserver());

        System.out.println("--- Create ---");
        var todo = todoService.create("Learn Java Design Patterns");

        System.out.println("\n--- Update ---");
        todoService.update(todo.getId(), "Practice Observer and Strategy Patterns", true);

        System.out.println("\n--- Change preference to LOG ---");
        todoService.setPreference(NotificationPreference.LOG);
        todoService.create("Build a notification project");

        System.out.println("\n--- List ---");
        todoService.findAll().forEach(System.out::println);

        System.out.println("\n--- Delete ---");
        todoService.delete(todo.getId());
    }
}
