package com.example.practicaparacompose1.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.practicaparacompose1.domain.model.examenModels.Login

@Composable
fun LoginLandscape(
    login: Login,
    onChangeLogin: (Login) -> Unit,
    requestLogin: () -> Unit,
) {
    Row(Modifier.fillMaxWidth()) {

        Column(Modifier.weight(0.1F)) {
            Icons.Default.Person
        }
        TextField(
            modifier = Modifier.weight(0.2F),
            value = login.username,
            onValueChange = { username: String -> onChangeLogin(login.copy(username = username)) }
        )



        Column(Modifier.weight(0.1F)) {
            Icons.Default.Lock
        }
        TextField(
            modifier = Modifier.weight(0.2F),
            value = login.password,
            onValueChange = { password: String -> onChangeLogin(login.copy(password = password)) }
        )
        Row(Modifier.weight(0.05F)) { }
        Button(
            modifier = Modifier.weight(0.2F),
            onClick = {
                requestLogin()
            }
        ) {
            Text("Iniciar sesión")
        }
        Row(Modifier.weight(0.15F)) { }
    }
}