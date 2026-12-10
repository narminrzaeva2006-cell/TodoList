package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (cachedTodos == null) {
            cachedTodos = dataSource.getTodos().map { dto ->
                TodoItem(dto.id, dto.title, dto.description, dto.isCompleted)
            }.toMutableList()
        }
        return cachedTodos!!.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = cachedTodos ?: return
        val index = list.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = list[index]
            list[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}
