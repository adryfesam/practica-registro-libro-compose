package com.example.practicaherramientas

data class Libro(
    val id: String = java.util.UUID.randomUUID().toString(), // Un identificador único para poder eliminarlo correctamente
    val titulo: String,
    val autor: String,
    val anio: String,
    val genero: String,
    val isbn: String
)
