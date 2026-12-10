package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCaseTest {

    private class FakeTodoRepository : TodoRepository {
        private val items = mutableListOf(
            TodoItem(1, "Купить молоко", "2 литра", false),
            TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture", false)
        )

        override suspend fun getTodos(): List<TodoItem> = items.toList()

        override suspend fun toggleTodo(id: Int) {
            val idx = items.indexOfFirst { it.id == id }
            if (idx != -1) {
                items[idx] = items[idx].copy(isCompleted = !items[idx].isCompleted)
            }
        }
    }

    @Test
    fun getTodosUseCase_returnsThreeTasks() = runTest {
        val useCase = GetTodosUseCase(FakeTodoRepository())
        val result = useCase()
        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repo = FakeTodoRepository()
        val getUseCase = GetTodosUseCase(repo)
        val toggleUseCase = ToggleTodoUseCase(repo)

        toggleUseCase(1)
        val updated = getUseCase().first { it.id == 1 }
        assertTrue(updated.isCompleted)
    }
}
