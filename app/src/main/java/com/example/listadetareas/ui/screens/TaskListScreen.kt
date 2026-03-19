package com.example.listadetareas.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.listadetareas.domain.Task

@Composable
fun TaskListScreen(tasks: List<Task>) { // <--- AHORA SÍ RECIBE LAS TAREAS

    Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            // Usamos la lista real que nos manda la base de datos
            items(tasks) { task ->
                Text(text = task.title, modifier = Modifier.padding(8.dp))
                HorizontalDivider()
            }
        }
    }
}