package com.example.todoapp.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import kotlin.text.format
// Add this line
import java.util.Locale


class TodoModel: ViewModel() {
    private val _todoItem = MutableStateFlow<List<TodoItem>>(emptyList())
    val todoItem = _todoItem

    private var currentId = 0

    fun addToDoItem(title: String, description: String){
        val currentTime = SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
        val newToDoItem = TodoItem(
            id= currentId++,
            title = title,
            shrtDes = description,
            time = currentTime)
        _todoItem.value += newToDoItem
    }
}