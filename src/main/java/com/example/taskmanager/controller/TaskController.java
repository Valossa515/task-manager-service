package com.example.taskmanager.controller;

import com.example.taskmanager.commands.CompleteTaskCommand;
import com.example.taskmanager.commands.CreateTaskCommand;
import com.example.taskmanager.commands.DeleteTaskCommand;
import com.example.taskmanager.commands.UpdateTaskCommand;
import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.domain.TaskStatus;
import com.example.taskmanager.queries.GetAllTasksQuery;
import com.example.taskmanager.queries.GetTaskByIdQuery;
import com.example.taskmanager.queries.dto.TaskListResponse;
import io.github.valossa515.spring_courier.core.Courier;
import io.github.valossa515.spring_courier.core.support.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "API de gerenciamento de tarefas (CQRS com Spring Courier)")
public class TaskController {

    private final Courier courier;

    @Operation(
            summary = "Criar tarefa",
            description = "Cria uma nova tarefa. Dispara um Command que é validado pelo pipeline "
                    + "e, após a criação, publica uma notificação assíncrona (TaskCreatedEvent)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Tarefa criada com sucesso",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (título vazio, prioridade nula, etc.)",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
    })
    @PostMapping
    public ResponseEntity<Response<TaskResponse>> createTask(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados da nova tarefa",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateTaskCommand.class))
            )
            @RequestBody CreateTaskCommand command) {
        Response<TaskResponse> response = courier.send(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Buscar tarefa por ID",
            description = "Executa uma Query para buscar uma tarefa específica pelo seu UUID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa encontrada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
    })
    @GetMapping("/{id}")
    public ResponseEntity<Response<TaskResponse>> getTaskById(
            @Parameter(description = "UUID da tarefa", required = true,
                    example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id) {
        Response<TaskResponse> response = courier.send(new GetTaskByIdQuery(id));
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Listar tarefas",
            description = "Executa uma Query para listar todas as tarefas. "
                    + "Permite filtrar opcionalmente por status (PENDING, IN_PROGRESS, COMPLETED, CANCELLED)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = Response.class)))
    })
    @GetMapping
    public ResponseEntity<Response<TaskListResponse>> getAllTasks(
            @Parameter(description = "Filtro opcional por status", example = "PENDING")
            @RequestParam(required = false) TaskStatus status) {
        Response<TaskListResponse> response = courier.send(new GetAllTasksQuery(status));
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Atualizar tarefa",
            description = "Envia um Command para atualizar os campos de uma tarefa existente. "
                    + "Campos nulos no body são ignorados (patch parcial)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
    })
    @PutMapping("/{id}")
    public ResponseEntity<Response<TaskResponse>> updateTask(
            @Parameter(description = "UUID da tarefa a ser atualizada", required = true,
                    example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Campos a serem atualizados",
                    required = true,
                    content = @Content(schema = @Schema(implementation = UpdateTaskCommand.class))
            )
            @RequestBody UpdateTaskCommand command) {
        UpdateTaskCommand commandWithId = new UpdateTaskCommand(
                id,
                command.title(),
                command.description(),
                command.status(),
                command.priority()
        );
        Response<TaskResponse> response = courier.send(commandWithId);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Completar tarefa",
            description = "Marca uma tarefa como COMPLETED. Dispara um Command que, ao concluir, "
                    + "publica uma notificação assíncrona (TaskCompletedEvent) para múltiplos handlers."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tarefa marcada como concluída",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = Response.class))),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
    })
    @PatchMapping("/{id}/complete")
    public ResponseEntity<Response<TaskResponse>> completeTask(
            @Parameter(description = "UUID da tarefa a ser completada", required = true,
                    example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id) {
        Response<TaskResponse> response = courier.send(new CompleteTaskCommand(id));
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Deletar tarefa",
            description = "Remove permanentemente uma tarefa pelo seu UUID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Tarefa deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "UUID da tarefa a ser deletada", required = true,
                    example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id) {
        courier.send(new DeleteTaskCommand(id));
        return ResponseEntity.noContent().build();
    }
}
