# Task Manager Service

Microserviço de gerenciamento de tarefas construído com **Spring Boot 3** e **[Spring Courier](https://github.com/Valossa515/spring-courier)** — uma biblioteca CQRS + Mediator leve para o ecossistema Spring.

## Arquitetura

O projeto segue o padrão **CQRS (Command Query Responsibility Segregation)** utilizando o Spring Courier como mediador:

```
┌─────────────────────────────────────────────────────┐
│                   REST Controller                    │
│                  (TaskController)                    │
└──────────────┬──────────────────┬───────────────────┘
               │                  │
         Commands              Queries
               │                  │
  ┌────────────▼──────┐  ┌───────▼────────────┐
  │  Validation       │  │  GetTaskByIdHandler │
  │  Pipeline         │  │  GetAllTasksHandler │
  │  (Validators)     │  │                     │
  └────────┬──────────┘  └────────────────────┘
           │
  ┌────────▼──────────┐
  │  Command Handlers │
  │  - CreateTask     │
  │  - UpdateTask     │
  │  - DeleteTask     │
  │  - CompleteTask   │
  └────────┬──────────┘
           │
     Notifications
           │
  ┌────────▼──────────────────────┐
  │  Notification Handlers        │
  │  - LogTaskCreated             │
  │  - SendNotificationOnCreated  │
  │  - LogTaskCompleted           │
  │  - SendCelebrationOnCompleted │
  └───────────────────────────────┘
```

## Tecnologias

- **Java 17**
- **Spring Boot 3.4.3**
- **Spring Courier 1.0.1** (CQRS + Mediator)
- **Spring Data JPA** + **H2 Database**
- **Lombok**

## Como Executar

```bash
# Compilar
./mvnw clean package

# Executar
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:taskdb`)

## Endpoints da API

### Criar Tarefa
```bash
POST /api/tasks
Content-Type: application/json

{
  "title": "Implementar feature X",
  "description": "Descrição detalhada da tarefa",
  "priority": "HIGH"
}
```

### Buscar Tarefa por ID
```bash
GET /api/tasks/{id}
```

### Listar Todas as Tarefas
```bash
GET /api/tasks
GET /api/tasks?status=PENDING
GET /api/tasks?status=COMPLETED
```

### Atualizar Tarefa
```bash
PUT /api/tasks/{id}
Content-Type: application/json

{
  "title": "Título atualizado",
  "description": "Nova descrição",
  "status": "IN_PROGRESS",
  "priority": "CRITICAL"
}
```

### Completar Tarefa
```bash
PATCH /api/tasks/{id}/complete
```

### Deletar Tarefa
```bash
DELETE /api/tasks/{id}
```

## Recursos do Spring Courier Utilizados

| Recurso | Uso no Projeto |
|---------|----------------|
| **Commands** | `CreateTaskCommand`, `UpdateTaskCommand`, `DeleteTaskCommand`, `CompleteTaskCommand` |
| **Queries** | `GetTaskByIdQuery`, `GetAllTasksQuery` |
| **Command Handlers** | Handlers separados para cada command, registrados via `@Service` |
| **Query Handlers** | Handlers separados para cada query |
| **Notifications** | `TaskCreatedEvent`, `TaskCompletedEvent` — múltiplos handlers por evento |
| **Validation Pipeline** | Validação automática de `CreateTaskCommand` e `UpdateTaskCommand` |
| **Async Notifications** | Publicação assíncrona de eventos via `courier.publishAsync()` |

## Estrutura do Projeto

```
src/main/java/com/example/taskmanager/
├── TaskManagerApplication.java
├── commands/
│   ├── CreateTaskCommand.java
│   ├── UpdateTaskCommand.java
│   ├── DeleteTaskCommand.java
│   ├── CompleteTaskCommand.java
│   ├── dto/
│   │   └── TaskResponse.java
│   ├── handler/
│   │   ├── CreateTaskHandler.java
│   │   ├── UpdateTaskHandler.java
│   │   ├── DeleteTaskHandler.java
│   │   └── CompleteTaskHandler.java
│   └── validator/
│       ├── CreateTaskValidator.java
│       └── UpdateTaskValidator.java
├── queries/
│   ├── GetTaskByIdQuery.java
│   ├── GetAllTasksQuery.java
│   ├── dto/
│   │   └── TaskListResponse.java
│   └── handler/
│       ├── GetTaskByIdHandler.java
│       └── GetAllTasksHandler.java
├── notifications/
│   ├── event/
│   │   ├── TaskCreatedEvent.java
│   │   └── TaskCompletedEvent.java
│   └── handler/
│       ├── LogTaskCreatedHandler.java
│       ├── SendNotificationOnTaskCreated.java
│       ├── LogTaskCompletedHandler.java
│       └── SendCelebrationOnTaskCompleted.java
├── controller/
│   └── TaskController.java
├── config/
│   └── ValidationConfig.java
├── domain/
│   ├── Task.java
│   ├── TaskStatus.java
│   └── TaskPriority.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── TaskNotFoundException.java
└── repository/
    └── TaskRepository.java
```

## Prioridades Disponíveis

- `LOW`
- `MEDIUM`
- `HIGH`
- `CRITICAL`

## Status Disponíveis

- `PENDING`
- `IN_PROGRESS`
- `COMPLETED`
- `CANCELLED`
