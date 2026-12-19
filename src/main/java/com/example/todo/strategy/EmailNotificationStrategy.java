package com.example.todo.strategy;

import com.example.todo.observer.TodoEvent;

public class EmailNotificationStrategy implements NotificationStrategy {
    private final String emailAddress;
    public EmailNotificationStrategy(String emailAddress) { this.emailAddress = emailAddress; }

    @Override public void send(TodoEvent event) {
        System.out.printf("[STRATEGY: EMAIL] Sending %s notification to %s for '%s'%n",
                event.type().name().toLowerCase(), emailAddress, event.todo().getTitle());
    }
}
