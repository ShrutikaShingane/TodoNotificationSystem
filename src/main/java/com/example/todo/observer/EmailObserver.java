package com.example.todo.observer;

public class EmailObserver implements TodoObserver {
    private final String emailAddress;

    public EmailObserver(String emailAddress) { this.emailAddress = emailAddress; }

    @Override public void onTodoChanged(TodoEvent event) {
        // Demo implementation: replace this with JavaMail or an email API in production.
        System.out.printf("[EMAIL to %s] Todo %s: %s%n",
                emailAddress, event.type().name().toLowerCase(), event.todo().getTitle());
    }
}
