package com.example.taskmanager.config;

import com.example.taskmanager.commands.CreateTaskCommand;
import com.example.taskmanager.commands.UpdateTaskCommand;
import com.example.taskmanager.commands.dto.TaskResponse;
import com.example.taskmanager.commands.validator.CreateTaskValidator;
import com.example.taskmanager.commands.validator.UpdateTaskValidator;
import io.github.valossa515.spring_courier.core.validation.ValidationBehavior;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ValidationConfig {

    @Bean
    public ValidationBehavior<CreateTaskCommand, TaskResponse> createTaskValidationBehavior() {
        return new ValidationBehavior<>(List.of(new CreateTaskValidator()));
    }

    @Bean
    public ValidationBehavior<UpdateTaskCommand, TaskResponse> updateTaskValidationBehavior() {
        return new ValidationBehavior<>(List.of(new UpdateTaskValidator()));
    }
}
