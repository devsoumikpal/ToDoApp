package com.example.todoapp.model

data class TodoItem(
    val id : Int,
    val title: String,
    val shrtDes: String,
    val time: String,
    val edit: Boolean = false
)