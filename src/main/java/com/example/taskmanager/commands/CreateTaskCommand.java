package com.example.taskmanager.commands;

import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.TaskPriority;
import io.github.valossa515.spring_courier.core.interfaces.ICommand;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Comando para criação de uma nova tarefa")
public record CreateTaskCommand(
        @Schema(description = "Título da tarefa", example = "Implementar feature CQRS", requiredMode = Schema.RequiredMode.REQUIRED)
        String title,

        @Schema(description = "Descrição detalhada da tarefa", example = "Criar microserviço usando Spring Courier", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
        String description,

        @Schema(description = "Prioridade da tarefa", example = "HIGH", requiredMode = Schema.RequiredMode.REQUIRED)
        TaskPriority priority
) implements ICommand<TaskResponse> {
}
