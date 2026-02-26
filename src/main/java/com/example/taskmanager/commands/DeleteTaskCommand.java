package com.example.taskmanager.commands;

import io.github.valossa515.spring_courier.core.interfaces.ICommand;

import java.util.UUID;

public record DeleteTaskCommand(
        UUID id
) implements ICommand<Void> {
}
