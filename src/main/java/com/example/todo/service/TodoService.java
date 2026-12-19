package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.observer.TodoEvent;
import com.example.todo.observer.TodoObserver;
import com.example.todo.strategy.*;
import java.util.*;

public class TodoService {
    private final Map<Integer, Todo> todos = new LinkedHashMap<>();
    private final List<TodoObserver> observers = new ArrayList<>();
    private final Map<NotificationPreference, NotificationStrategy> strategies = new EnumMap<>(NotificationPreference.class);
    private NotificationPreference preference;
    private int nextId = 1;

    public TodoService(String emailAddress, NotificationPreference preference) {
        this.preference = Objects.requireNonNull(preference);
        strategies.put(NotificationPreference.EMAIL, new EmailNotificationStrategy(emailAddress));
        strategies.put(NotificationPreference.LOG, new LoggingNotificationStrategy());
    }

    public void addObserver(TodoObserver observer) { observers.add(Objects.requireNonNull(observer)); }
    public void removeObserver(TodoObserver observer) { observers.remove(observer); }
    public void setPreference(NotificationPreference preference) { this.preference = Objects.requireNonNull(preference); }

    public Todo create(String title) {
        validateTitle(title);
        Todo todo = new Todo(nextId++, title.trim());
        todos.put(todo.getId(), todo);
        notifyListeners(new TodoEvent(TodoEvent.Type.CREATED, todo));
        return todo;
    }

    public Optional<Todo> findById(int id) { return Optional.ofNullable(todos.get(id)); }

    public List<Todo> findAll() { return List.copyOf(todos.values()); }

    public Todo update(int id, String newTitle, boolean completed) {
        validateTitle(newTitle);
        Todo todo = getExisting(id);
        todo.setTitle(newTitle.trim());
        todo.setCompleted(completed);
        notifyListeners(new TodoEvent(TodoEvent.Type.UPDATED, todo));
        return todo;
    }

    public boolean delete(int id) {
        Todo removed = todos.remove(id);
        if (removed == null) return false;
        notifyListeners(new TodoEvent(TodoEvent.Type.DELETED, removed));
        return true;
    }

    private Todo getExisting(int id) {
        Todo todo = todos.get(id);
        if (todo == null) throw new NoSuchElementException("Todo not found: " + id);
        return todo;
    }

    private void notifyListeners(TodoEvent event) {
        for (TodoObserver observer : List.copyOf(observers)) observer.onTodoChanged(event);
        strategies.get(preference).send(event);
    }

    private static void validateTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Todo title cannot be empty.");
    }
}
