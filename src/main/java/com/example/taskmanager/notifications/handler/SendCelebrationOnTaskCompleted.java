package com.example.taskmanager.notifications.handler;

import com.example.taskmanager.notifications.event.TaskCompletedEvent;
import io.github.valossa515.spring_courier.core.interfaces.NotificationHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SendCelebrationOnTaskCompleted implements NotificationHandler<TaskCompletedEvent> {

    @Override
    public void handle(TaskCompletedEvent event) {
        // Simulação de envio de notificação de celebração
        log.info("[CELEBRATION] Parabéns! Tarefa '{}' foi concluída com sucesso em {}!",
                event.title(), event.completedAt());
    }
}
