package com.example.taskmanager.commands.handler;

import com.example.taskmanager.commands.UpdateTaskCommand;
import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.CommandHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateTaskHandler implements CommandHandler<UpdateTaskCommand, TaskResponse> {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse handle(UpdateTaskCommand command) {
        log.info("Atualizando tarefa: {}", command.id());

        Task task = taskRepository.findById(command.id())
                .orElseThrow(() -> new TaskNotFoundException(command.id()));

        if (command.title() != null) {
            task.setTitle(command.title());
        }
        if (command.description() != null) {
            task.setDescription(command.description());
        }
        if (command.status() != null) {
            task.setStatus(command.status());
        }
        if (command.priority() != null) {
            task.setPriority(command.priority());
        }

        Task updated = taskRepository.save(task);

        log.info("Tarefa atualizada com sucesso: {}", updated.getId());

        return new TaskResponse(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription(),
                updated.getStatus(),
                updated.getPriority(),
                updated.getCreatedAt(),
                updated.getUpdatedAt(),
                updated.getCompletedAt()
        );
    }
}
