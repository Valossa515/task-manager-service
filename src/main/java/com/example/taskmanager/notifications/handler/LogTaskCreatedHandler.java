package com.example.taskmanager.notifications.handler;

import com.example.taskmanager.notifications.event.TaskCreatedEvent;
import io.github.valossa515.spring_courier.core.interfaces.NotificationHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LogTaskCreatedHandler implements NotificationHandler<TaskCreatedEvent> {

    @Override
    public void handle(TaskCreatedEvent event) {
        log.info("[AUDIT] Nova tarefa criada - ID: {}, Título: '{}', Prioridade: {}",
                event.taskId(), event.title(), event.priority());
    }
}
