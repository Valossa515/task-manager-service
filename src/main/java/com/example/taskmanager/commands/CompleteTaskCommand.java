package com.example.taskmanager.commands;

import com.example.taskmanager.commands.dto.TaskResponse;
import io.github.valossa515.spring_courier.core.interfaces.ICommand;

import java.util.UUID;

public record CompleteTaskCommand(
        UUID id
) implements ICommand<TaskResponse> {
}
