package com.example.taskmanager.queries.handler;

import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.Task;
import com.example.taskmanager.queries.GetAllTasksQuery;
import com.example.taskmanager.queries.dto.TaskListResponse;
import com.example.taskmanager.repository.TaskRepository;
import io.github.valossa515.spring_courier.core.interfaces.QueryHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetAllTasksHandler implements QueryHandler<GetAllTasksQuery, TaskListResponse> {

    private final TaskRepository taskRepository;

    @Override
    public TaskListResponse handle(GetAllTasksQuery query) {
        log.info("Buscando todas as tarefas. Filtro de status: {}", query.status());

        List<Task> tasks;

        if (query.status() != null) {
            tasks = taskRepository.findByStatus(query.status());
        } else {
            tasks = taskRepository.findAll();
        }

        List<TaskResponse> taskResponses = tasks.stream()
                .map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getPriority(),
                        task.getCreatedAt(),
                        task.getUpdatedAt(),
                        task.getCompletedAt()
                ))
                .toList();

        return new TaskListResponse(taskResponses, taskResponses.size());
    }
}
