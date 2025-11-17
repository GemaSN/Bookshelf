package com.davant.bookshelf.model

// Clase para ver como esta compuesto el libro
data class Book(
    val title: String,
    val author: String,
    val isbn: String,
    val year: String = "1990",
    val publisher: String = "None",
    var isFavorite: Boolean = false
)