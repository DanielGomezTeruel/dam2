package org.example.springito.domain.model;

import java.util.Objects;

public class CosaClass {

    private final int id;
    private final String nombre;

    public CosaClass(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "CosaClass{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CosaClass cosaClass = (CosaClass) o;
        return id == cosaClass.id && Objects.equals(nombre, cosaClass.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }
}
