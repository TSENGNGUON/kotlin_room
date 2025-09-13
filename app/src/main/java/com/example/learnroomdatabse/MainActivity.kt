package com.example.learnroomdatabse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.learnroomdatabse.db.UserDatabase
import com.example.learnroomdatabse.ui.theme.LearnRoomDatabseTheme
import com.example.learnroomdatabse.ui.theme.UserScreen
import com.example.learnroomdatabse.viewmodel.UserViewModel
import com.example.learnroomdatabse.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = UserDatabase.getDatabase(applicationContext)

        val repository = UserRepository(database.userDao())
//        val factor = UserViewModelFactory(repository = repository)
        val viewModel = ViewModelProvider(
            this, UserViewModelFactory(repository)
        )[UserViewModel::class.java]
        setContent {
            UserScreen(viewModel)
        }
    }
}

