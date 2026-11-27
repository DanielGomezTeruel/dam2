package com.example.examenfinal1evviews.data


import com.example.examenfinal1evviews.domain.model.Libro
import com.example.examenfinal1evviews.domain.model.Persona

object Personas {
    private var personas = mutableListOf(
        Persona(
            id = 1,
            nombre = "Lucía",
            selected = false,
            libros = mutableListOf(
                Libro(
                    titulo = "El nombre del viento",
                    autor = "Patrick Rothfuss",
                    genero = "Fantasía",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
            ),
        ), Persona(
            id = 2,
            nombre = "Marco",
            selected = false,
            libros = mutableListOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                    selected = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
            ),
        ), Persona(
            id = 3,
            nombre = "Sofía",
            selected = false,
            libros = mutableListOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                    selected = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                )
        ),
        Persona(
            id = 4,
            nombre = "Daniel",
            selected = false,
            libros = mutableListOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                    selected = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
            )
        ), Persona(
            id = 5,
            nombre = "Elena",
            selected = false,
            libros = mutableListOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                    selected = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                    selected = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                    selected = false,
                ),
            ),
        ),)

    fun dameLista() = personas.toList()


    fun deletePersona(): Boolean{
        var selectedPersona : Persona? = null
            personas.forEach { persona ->
                if (persona.selected) {
                    selectedPersona = persona
                }
            }
            if (selectedPersona != null) {
                if(selectedPersona.libros.isEmpty()) {
                    personas.remove(selectedPersona)
                    return true
                }
            }
            return false
    }

    fun deleteLibro() {
        var selectedPersona : Persona? = null
        personas.forEach { persona ->
            if (persona.selected) {
                selectedPersona = persona;
            }
        }
        if(selectedPersona!=null) {
            var selectedLibro : Libro? = null
            selectedPersona.libros.forEach { libro ->
                if (libro.selected) {
                    selectedLibro = libro;
                }
            }
            selectedPersona.libros =
                selectedPersona.libros.filterNot { l -> l == selectedLibro } as MutableList<Libro>
        }
    }


    fun addLibro(libro:Libro){
        personas.forEach { persona ->
            if (persona.selected) {
                val newList : MutableList<Libro> = persona.libros.toMutableList()
                newList.add(libro)
                persona.libros = newList.toMutableList()
            }
        }
    }

    fun selectPersona(persona: Persona) {
        personas = personas.map {
            it.copy(selected = it.id == persona.id)
        }.toMutableList()
    }

    fun selectLibro(libro: Libro) : Persona?{
        var selectedPersona : Persona? = null
        personas.forEach { persona ->
            if (persona.selected) {
                selectedPersona = persona;
            }
        }
        if(selectedPersona!=null){
            selectedPersona.libros = selectedPersona.libros.map {
                it.copy(selected = it == libro)
            }.toMutableList()
        }
        return selectedPersona
    }

}