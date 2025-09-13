package com.example.learnroomdatabse.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learnroomdatabse.UserRepository
import com.example.learnroomdatabse.data.User
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository
): ViewModel(){

    val allUsers = repository.allUsers

    fun insert(user: User){
        viewModelScope.launch {
            repository.insert(user)
        }
    }

    fun update(user: User){
        viewModelScope.launch { repository.update(user) }
    }

    fun delete(user: User){
        viewModelScope.launch { repository.delete(user) }
    }

}