package com.davant.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.davant.bookshelf.model.Book
import com.davant.bookshelf.routes.Routes.*
import com.davant.bookshelf.ui.AddBookScreen
import com.davant.bookshelf.ui.LibraryScreen
import com.davant.bookshelf.ui.LoginScreen
import com.davant.bookshelf.ui.theme.BookshelfTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookshelfTheme { // Tema visual de la app

                // Si se modifica la lista la UI se recompone automáticamente
                // Remember -> guarda el estado
                // mutableStateOf -> Reaccion ante cambios en la lista
                // Comienza con 4 libros, sus atributos estaran definidos en una clase nueva llamada Book
                var books by remember { mutableStateOf(mutableListOf<Book>(
                    Book("Vencer al dragón", "Barbara Hambly", "978-8413147000"),
                    Book("Los diablos", "Joe Abercrombie", "978-8411489836"),
                    Book("Los jardines de la luna", "Steven Erikson", "978-8418037528"),
                    Book("El camino de los reyes", "Brandon Sanderson", "978-8466657662")
                )) }

                // navController -> Controla la navegación entre pantallas
                // NavHost -> Define las rutas disponibles y cual será la del login
                val navControl = rememberNavController()
                // Ruta inicial que se mostrara al iniciar la aplicación
                NavHost(navController = navControl, startDestination = Login.route) {

                    // Creamos la pantalla LoginScreen
                    composable(route = Login.route) {
                        // Inicias la pantalla del LoginScreen
                        LoginScreen(navControl)
                    }

                    // Creamos la pantalla MainScreen
                    // Lo que está dentro de las llaves se ejecuta cuando el usuario navega a "MainScreen"
                    composable(Main.route) {

                        LibraryScreen(navControl, books) {
                            isbn ->
                            books = books.map { book ->
                                if (book.isbn == isbn)
                                    book.copy(isFavorite = !book.isFavorite)
                                else
                                    book
                            }.toMutableList()
                        }
                    }

                    // Creamos la pantalla AddBookScreen
                    composable(Add.route) {
                        // Inicias la pantalla de AddBookScreen
                        AddBookScreen(navControl) { books.add(it) }
                    }
                }
            }
        }
    }

}