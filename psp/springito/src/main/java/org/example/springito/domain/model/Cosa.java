package org.example.springito.domain.model;


public record Cosa(Long id, String nombre, String nombreHash) {

    public Cosa() {
        this(0L, null, null);
    }

}
