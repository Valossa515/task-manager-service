package com.example.taskmanager.notifications.handler;

import com.example.taskmanager.notifications.event.TaskCompletedEvent;
import io.github.valossa515.spring_courier.core.interfaces.NotificationHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LogTaskCompletedHandler implements NotificationHandler<TaskCompletedEvent> {

    @Override
    public void handle(TaskCompletedEvent event) {
        log.info("[AUDIT] Tarefa completada - ID: {}, Título: '{}', Completada em: {}",
                event.taskId(), event.title(), event.completedAt());
    }
}
