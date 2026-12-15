package org.example.springito.ui.model;

public record RegistroRequest(
        String username,
        String password,
        String email,
        String name
) {}

