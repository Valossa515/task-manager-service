package com.example.taskmanager.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskManagerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Manager Service API")
                        .description("""
                                API REST de gerenciamento de tarefas construída com **Spring Boot 3** \
                                e **Spring Courier** — biblioteca CQRS + Mediator leve para o ecossistema Spring.

                                ## Arquitetura CQRS

                                Todos os endpoints são processados via padrão **Command/Query Separation**:

                                - **Commands** (`POST`, `PUT`, `PATCH`, `DELETE`) — alteram estado e podem disparar **Notifications** assíncronas.
                                - **Queries** (`GET`) — apenas leitura, sem efeitos colaterais.
                                - **Validation Pipeline** — valida automaticamente os Commands antes da execução.
                                - **Notifications** — eventos publicados assincronamente para múltiplos handlers (logs, alertas, etc.).
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Felipe Martins")
                                .url("https://github.com/Valossa515"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .externalDocs(new ExternalDocumentation()
                        .description("Spring Courier — Biblioteca CQRS")
                        .url("https://github.com/Valossa515/spring-courier"));
    }
}
