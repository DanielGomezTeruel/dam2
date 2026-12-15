package org.example.springito.domain.model;

public record Usuario(
        Long id,
        String username,
        String password,
        String email,
        String name,
        String codigoActivacion,
        Boolean activado
) {

    public Usuario(Long id, String username, String password){
        this(id, username, password, "", "", "", false);
    }
}
