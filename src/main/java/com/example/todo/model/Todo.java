package com.example.todo.model;

public class Todo {
    private final int id;
    private String title;
    private boolean completed;

    public Todo(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }
    public void setTitle(String title) { this.title = title; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override public String toString() {
        return "Todo{id=" + id + ", title='" + title + "', completed=" + completed + "}";
    }
}
