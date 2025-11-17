package com.davant.bookshelf.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.davant.bookshelf.model.Book
import com.davant.bookshelf.routes.Routes.*

@Composable
fun AddBookScreen(navController: NavHostController, onAddBook: (Book) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var title by rememberSaveable { mutableStateOf("") }
        var author by rememberSaveable { mutableStateOf("") }
        var isbn by rememberSaveable { mutableStateOf("") }

        Text(modifier = Modifier.fillMaxWidth(), text = "Title")
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = title,
            onValueChange = { title = it },
            placeholder = { Text("The Lord of the Rings") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(modifier = Modifier.fillMaxWidth(), text = "Author")
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = author,
            onValueChange = { author = it },
            placeholder = { Text("J.R.R. Tolkien") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(modifier = Modifier.fillMaxWidth(), text = "ISBN")
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = isbn,
            onValueChange = { isbn = it },
            placeholder = { Text("9780544003415") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            onAddBook(Book(title, author, isbn))
            navController.navigate(Main.route)
        }) {
            Text("Add Book")
        }
    }
}