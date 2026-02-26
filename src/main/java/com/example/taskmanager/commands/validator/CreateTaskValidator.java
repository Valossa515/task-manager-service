package com.example.taskmanager.commands.validator;

import com.example.taskmanager.commands.CreateTaskCommand;
import io.github.valossa515.spring_courier.core.validation.Validator;
import io.github.valossa515.spring_courier.core.validation.ValidationError;
import io.github.valossa515.spring_courier.core.validation.ValidationResult;

import java.util.ArrayList;
import java.util.List;

public class CreateTaskValidator implements Validator<CreateTaskCommand> {

    @Override
    public ValidationResult validate(CreateTaskCommand command) {
        List<ValidationError> errors = new ArrayList<>();

        if (command.title() == null || command.title().isBlank()) {
            errors.add(new ValidationError("title", "Título não pode ser vazio"));
        } else if (command.title().length() > 200) {
            errors.add(new ValidationError("title", "Título não pode ter mais de 200 caracteres"));
        }

        if (command.description() != null && command.description().length() > 1000) {
            errors.add(new ValidationError("description", "Descrição não pode ter mais de 1000 caracteres"));
        }

        if (command.priority() == null) {
            errors.add(new ValidationError("priority", "Prioridade é obrigatória"));
        }

        return errors.isEmpty() ? ValidationResult.success() : ValidationResult.failure(errors);
    }
}
