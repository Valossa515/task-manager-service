package com.example.taskmanager.commands.handler;

import com.example.taskmanager.commands.DeleteTaskCommand;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.CommandHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeleteTaskHandler implements CommandHandler<DeleteTaskCommand, Void> {

    private final TaskRepository taskRepository;

    @Override
    public Void handle(DeleteTaskCommand command) {
        log.info("Deletando tarefa: {}", command.id());

        if (!taskRepository.existsById(command.id())) {
            throw new TaskNotFoundException(command.id());
        }

        taskRepository.deleteById(command.id());

        log.info("Tarefa deletada com sucesso: {}", command.id());
        return null;
    }
}
