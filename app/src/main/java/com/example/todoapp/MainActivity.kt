package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todoapp.ViewModel.TaskViewModel
import com.example.todoapp.ViewModel.TaskViewModelFactory
import com.example.todoapp.ui.Screens.TodoListScreen
import com.example.todoapp.ui.theme.TODOAppTheme

class MainActivity : ComponentActivity() {

    private val viewModel : TaskViewModel by viewModels { TaskViewModelFactory(application) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TODOAppTheme {
                TodoListScreen(viewModel = viewModel)

            }
        }
    }
}

