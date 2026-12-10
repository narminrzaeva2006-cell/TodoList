package com.example.todolist.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoItemCard(
    todo: TodoItem,
    onCheckedChange: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = { onCheckedChange() },
                modifier = Modifier.testTag("checkbox_${todo.id}")
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = todo.title, style = MaterialTheme.typography.titleMedium)
                Text(text = todo.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
