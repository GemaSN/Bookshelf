package com.davant.bookshelf.routes

//Rutas

// sealed class -> clase que limita la herencia, representa conjuntos cerrados de opciones
sealed class Routes(val route:String) {
    object Login : Routes("LoginScreen")
    object Main : Routes("MainScreen")
    object Add : Routes("AddBookScreen")
}