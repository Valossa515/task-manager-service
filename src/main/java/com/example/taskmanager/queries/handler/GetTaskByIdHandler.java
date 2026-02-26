package com.example.taskmanager.queries.handler;

import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.queries.GetTaskByIdQuery;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.QueryHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetTaskByIdHandler implements QueryHandler<GetTaskByIdQuery, TaskResponse> {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse handle(GetTaskByIdQuery query) {
        log.info("Buscando tarefa por ID: {}", query.id());

        Task task = taskRepository.findById(query.id())
                .orElseThrow(() -> new TaskNotFoundException(query.id()));

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getCreatedAt(),
                task.getUpdatedAt(),
                task.getCompletedAt()
        );
    }
}
