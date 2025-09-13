package com.example.learnroomdatabse.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text

import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.learnroomdatabse.data.User
import com.example.learnroomdatabse.viewmodel.UserViewModel
import kotlinx.coroutines.launch

@Composable
fun UserScreen(viewModel: UserViewModel){
    val users by viewModel.allUsers.collectAsState(
        initial = emptyList()
    )

    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {
        TextField(
            value = name,
            onValueChange =
                {
                    name = it
                },
            label = {
                Text("Name")
            }
        )

        TextField(
            value = email,
            onValueChange =
                {
                    email = it
                },
            label = {
                Text("Email")
            }
        )
        Button (
            onClick = {
                scope.launch {
                    viewModel.insert(
                        User(name = name,
                            email = email
                        )
                    )
                }
            }

        ) {

        Text("Add User")
        }

        users.forEach {
            user ->
            Row {
                Text(user.name)
                Button(onClick = {
                    scope.launch {
                        viewModel.delete(user)
                    }
                }) {
                    Text("Delete")
                }
            }
        }

    }
}