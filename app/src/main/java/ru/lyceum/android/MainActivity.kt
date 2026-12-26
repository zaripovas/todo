package ru.lyceum.android

import android.os.Bundle
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TextField
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.lyceum.android.ui.theme.LyceumCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LyceumCourseTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        TodoScreen()
                    }
                }
            }
        }
    }
}

data class TodoItem(
    val id: Int,
    val title: String,
    val isDone: Boolean = false
)

@Composable
fun TodoScreen(modifier: Modifier = Modifier) {

    val tasks = remember {
        mutableStateListOf<TodoItem>()
    }

    var newTask by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Мои дела",
            fontSize = 28.sp
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            TextField(
                value = newTask,
                onValueChange = {
                    newTask = it
                },
                label = {
                    Text("Новая задача")
                },
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {
                    if (newTask.isNotBlank()) {

                        val nextId =
                            (tasks.maxOfOrNull { it.id } ?: 0) + 1

                        tasks.add(
                            TodoItem(
                                id = nextId,
                                title = newTask
                            )
                        )

                        newTask = ""
                    }
                }
            ) {
                Text("+")
            }
        }

        Text("Список задач:")

        LazyColumn {
            itemsIndexed(tasks) { index, task ->
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = task.isDone,
                        onCheckedChange = {
                            tasks[index] = task.copy(
                                isDone = it
                            )
                        }
                    )
                    Text(
                        text = task.title,
                        modifier = Modifier.weight(1f),
                        textDecoration =
                            if (task.isDone)
                                TextDecoration.LineThrough
                            else
                                TextDecoration.None
                    )
                    Button(
                        onClick = {
                            tasks.removeAt(index)
                        }
                    ) {
                        Text("Удалить")
                    }
                }
            }
        }
    }
}