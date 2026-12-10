package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoItemCard
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onTodoClick: (Int) -> Unit
) {
    val todos by viewModel.todos.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(todos) { todo ->
            TodoItemCard(
                todo = todo,
                onCheckedChange = { viewModel.onToggleTodo(todo.id) },
                onClick = { onTodoClick(todo.id) }
            )
        }
    }
}

@Composable
fun TodoDetailScreen(
    todo: TodoItem?,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.semantics { contentDescription = "Назад" }
        ) {
            Text("← Назад")
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (todo != null) {
            Text(text = todo.title, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = todo.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (todo.isCompleted) "Выполнено" else "Не выполнено",
                color = if (todo.isCompleted) Color(0xFF2E7D32) else Color.Red,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
