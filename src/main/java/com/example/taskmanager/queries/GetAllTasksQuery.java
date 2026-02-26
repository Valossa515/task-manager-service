package com.example.taskmanager.queries;

import com.example.taskmanager.domain.TaskStatus;
import com.example.taskmanager.queries.dto.TaskListResponse;
import io.github.valossa515.spring_courier.core.interfaces.IQuery;

public record GetAllTasksQuery(
        TaskStatus status
) implements IQuery<TaskListResponse> {
}
