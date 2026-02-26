package com.example.taskmanager.commands;

import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.TaskPriority;
import com.example.taskmanager.domain.TaskStatus;
import io.github.valossa515.spring_courier.core.interfaces.ICommand;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Comando para atualização de uma tarefa existente")
public record UpdateTaskCommand(
        @Schema(description = "ID da tarefa (preenchido automaticamente pela URL)", hidden = true)
        UUID id,

        @Schema(description = "Novo título da tarefa", example = "Título atualizado")
        String title,

        @Schema(description = "Nova descrição da tarefa", example = "Descrição atualizada")
        String description,

        @Schema(description = "Novo status da tarefa", example = "IN_PROGRESS")
        TaskStatus status,

        @Schema(description = "Nova prioridade da tarefa", example = "CRITICAL")
        TaskPriority priority
) implements ICommand<TaskResponse> {
}
