package com.example.todoapp.ui.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.Data.RoomDataBase.TaskItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable


 fun TaskEditorDialogue(
    task : TaskItem?,
    onSave : (String) -> Unit,
    onDismiss : () -> Unit,
){

    var taskName by remember { mutableStateOf(task?.taskName ?:"") }

    ModalBottomSheet(
        onDismissRequest = {onDismiss()},
        containerColor = Color.White,
    ) {
        Column (
            modifier = Modifier.fillMaxWidth().padding(24.dp).navigationBarsPadding()
        ){
            Text(text = if (task== null )"Create new task" else "Update Task",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(value = taskName,
                onValueChange = {taskName = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(text = "Task name")},
                shape = RoundedCornerShape(15.dp))

            Spacer(modifier = Modifier.height(24.dp))

           Button(onClick = {onSave(taskName.trim())},
               modifier = Modifier.fillMaxWidth().height(50.dp),
               colors = ButtonDefaults.buttonColors(Color.Black),
               shape = RoundedCornerShape(15.dp),
               enabled = taskName.isNotBlank()
               ) {
               Text(text = "Save Task",
                   fontSize = 16.sp)
           }

        }
    }
}