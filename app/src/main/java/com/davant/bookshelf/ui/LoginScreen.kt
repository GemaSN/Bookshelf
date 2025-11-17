package com.davant.bookshelf.ui

import android.util.Patterns
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.*
import androidx.compose.ui.res.*
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import com.davant.bookshelf.R.*
import com.davant.bookshelf.routes.Routes.*


@Composable
fun LoginScreen(navController: NavHostController) {
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(vertical = 24.dp)) {
        Header(Modifier.align(Alignment.TopStart))
        Body(Modifier.align(Alignment.Center), navController)
        Footer(Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
fun Footer(modifier: Modifier) {
    Text(text = "Version 1.0.20251110",
        modifier = modifier)
}

@Composable
fun Header(modifier: Modifier) {
    Icon(imageVector = Icons.Filled.Close,
        contentDescription = "IconodeCierreApp",
        modifier = modifier
    )
}

@Composable
fun Body(modifier: Modifier, navController: NavHostController) {
    var mail by rememberSaveable{ mutableStateOf("") }
    Column(modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally) {

        Logo()

        Spacer(modifier = Modifier.height(12.dp))

        Email(mail) { mail = it }

        Spacer(modifier = Modifier.height(12.dp))

        LoginButton(isMailValid(mail), navController)

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun Email(mail: String, onValueChange: (String) -> Unit) {
    TextField(value = mail,
        onValueChange = { onValueChange(it) },
        maxLines = 1,
        singleLine = true,
        label = { Text("Email") },
        placeholder = { Text("email@example.com")}
    )
}

fun isMailValid(email:String) =
    Patterns.EMAIL_ADDRESS.matcher(email).matches()

@Composable
fun LoginButton(ena:Boolean, navController:NavHostController){
    Button(enabled = ena,
        onClick = { navController.navigate(Main.route) }) {
        Text("LOGIN")
    }
}

@Composable
fun Logo(){
    //Image(painter = painterResource(drawable.mybookshelf),
      //  contentDescription = "Logo")
}