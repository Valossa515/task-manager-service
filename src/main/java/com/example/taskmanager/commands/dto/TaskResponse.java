package com.example.taskmanager.commands.dto;

import com.example.taskmanager.domain.TaskPriority;
import com.example.taskmanager.domain.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "Representação de uma tarefa")
public record TaskResponse(
        @Schema(description = "ID único da tarefa", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID id,

        @Schema(description = "Título da tarefa", example = "Implementar feature CQRS")
        String title,

        @Schema(description = "Descrição detalhada da tarefa", example = "Criar microserviço usando Spring Courier")
        String description,

        @Schema(description = "Status atual da tarefa", example = "PENDING")
        TaskStatus status,

        @Schema(description = "Prioridade da tarefa", example = "HIGH")
        TaskPriority priority,

        @Schema(description = "Data/hora de criação", example = "2026-02-26T10:30:00")
        LocalDateTime createdAt,

        @Schema(description = "Data/hora da última atualização", example = "2026-02-26T11:00:00")
        LocalDateTime updatedAt,

        @Schema(description = "Data/hora de conclusão (null se não concluída)", example = "2026-02-26T15:00:00", nullable = true)
        LocalDateTime completedAt
) {
}
