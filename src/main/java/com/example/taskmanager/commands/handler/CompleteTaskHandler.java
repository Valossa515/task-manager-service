package com.example.taskmanager.commands.handler;

import com.example.taskmanager.commands.CompleteTaskCommand;
import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.notifications.event.TaskCompletedEvent;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.CommandHandler;
import io.github.valossa515.spring_courier.core.Courier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompleteTaskHandler implements CommandHandler<CompleteTaskCommand, TaskResponse> {

    private final TaskRepository taskRepository;
    private final Courier courier;

    @Override
    public TaskResponse handle(CompleteTaskCommand command) {
        log.info("Completando tarefa: {}", command.id());

        Task task = taskRepository.findById(command.id())
                .orElseThrow(() -> new TaskNotFoundException(command.id()));

        task.complete();
        Task completed = taskRepository.save(task);

        // Publica evento de tarefa completada (assíncrono)
        courier.publishAsync(new TaskCompletedEvent(
                completed.getId(),
                completed.getTitle(),
                completed.getCompletedAt()
        ));

        log.info("Tarefa completada com sucesso: {}", completed.getId());

        return new TaskResponse(
                completed.getId(),
                completed.getTitle(),
                completed.getDescription(),
                completed.getStatus(),
                completed.getPriority(),
                completed.getCreatedAt(),
                completed.getUpdatedAt(),
                completed.getCompletedAt()
        );
    }
}
