package org.example.springito.domain.model;


public record Cosa(int id, String nombre) {

    public Cosa() {
        this(0, null);
    }

}
