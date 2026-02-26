package com.example.taskmanager.queries.dto;

import com.example.taskmanager.commands.dto.TaskResponse;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Resposta paginada contendo lista de tarefas")
public record TaskListResponse(
        @Schema(description = "Lista de tarefas")
        List<TaskResponse> tasks,

        @Schema(description = "Total de tarefas retornadas", example = "5")
        int total
) {
}
