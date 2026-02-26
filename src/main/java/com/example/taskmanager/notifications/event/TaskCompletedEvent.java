package com.example.taskmanager.notifications.event;

import io.github.valossa515.spring_courier.core.interfaces.INotification;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskCompletedEvent(
        UUID taskId,
        String title,
        LocalDateTime completedAt
) implements INotification {
}
