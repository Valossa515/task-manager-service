package com.example.taskmanager.queries;

import com.example.taskmanager.commands.dto.TaskResponse;
import io.github.valossa515.spring_courier.core.interfaces.IQuery;

import java.util.UUID;

public record GetTaskByIdQuery(
        UUID id
) implements IQuery<TaskResponse> {
}
