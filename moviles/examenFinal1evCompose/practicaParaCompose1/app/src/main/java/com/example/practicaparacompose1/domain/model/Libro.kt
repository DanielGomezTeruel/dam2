package com.example.practicaparacompose1.domain.model

data class Libro (
    val titulo: String,
    val autor: String,
    val genero: String,
    var leido: Boolean,
){
    override fun equals(other: Any?): Boolean {
        if(other!=null) {
            other as Libro
            return this.titulo == other.titulo && this.autor == other.autor && this.genero == other.genero
        }else{
            return false
        }
    }
}