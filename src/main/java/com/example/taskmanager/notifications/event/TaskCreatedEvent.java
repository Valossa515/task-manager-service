package com.example.taskmanager.notifications.event;

import io.github.valossa515.spring_courier.core.interfaces.INotification;

import java.util.UUID;

public record TaskCreatedEvent(
        UUID taskId,
        String title,
        String priority
) implements INotification {
}
