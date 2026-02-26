package com.example.taskmanager.notifications.handler;

import com.example.taskmanager.notifications.event.TaskCreatedEvent;
import io.github.valossa515.spring_courier.core.interfaces.NotificationHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SendNotificationOnTaskCreated implements NotificationHandler<TaskCreatedEvent> {

    @Override
    public void handle(TaskCreatedEvent event) {
        // Simulação de envio de notificação (e-mail, push, etc.)
        log.info("[NOTIFICATION] Enviando notificação para nova tarefa: '{}' (Prioridade: {})",
                event.title(), event.priority());

        if ("CRITICAL".equals(event.priority())) {
            log.warn("[ALERT] Tarefa CRÍTICA criada! Notificação urgente enviada para: '{}'",
                    event.title());
        }
    }
}
