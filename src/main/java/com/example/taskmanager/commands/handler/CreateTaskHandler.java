package com.example.taskmanager.commands.handler;

import com.example.taskmanager.commands.CreateTaskCommand;
import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.domain.TaskStatus;
import com.example.taskmanager.notifications.event.TaskCreatedEvent;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.CommandHandler;
import io.github.valossa515.spring_courier.core.Courier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateTaskHandler implements CommandHandler<CreateTaskCommand, TaskResponse> {

    private final TaskRepository taskRepository;
    private final Courier courier;

    @Override
    public TaskResponse handle(CreateTaskCommand command) {
        log.info("Criando tarefa: {}", command.title());

        Task task = Task.builder()
                .title(command.title())
                .description(command.description())
                .priority(command.priority())
                .status(TaskStatus.PENDING)
                .build();

        Task saved = taskRepository.save(task);

        // Publica evento de tarefa criada (assíncrono)
        courier.publishAsync(new TaskCreatedEvent(saved.getId(), saved.getTitle(), saved.getPriority().name()));

        log.info("Tarefa criada com sucesso: {}", saved.getId());

        return new TaskResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription(),
                saved.getStatus(),
                saved.getPriority(),
                saved.getCreatedAt(),
                saved.getUpdatedAt(),
                saved.getCompletedAt()
        );
    }
}
