package com.example.todoapp.ui.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.Data.RoomDataBase.TaskItem
import com.example.todoapp.ui.theme.Gray
import com.example.todoapp.ui.theme.darkgrey


@Composable

fun ToDoItem(item: TaskItem,
             onEditClick: () -> Unit,
             onDeleteClick: () -> Unit,
             onCheckedChange: (Boolean) -> Unit){
    Card (
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(if (item.isDone)Color.LightGray.copy(alpha = 0.5f) else Color.White),
        border = BorderStroke(1.dp, color = Color.Black)
    ){
        Row (
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            IconButton(onClick = {
                onCheckedChange(!item.isDone)
            },
                modifier = Modifier.size(24.dp)) {
                Icon(imageVector = if(item.isDone) Icons.Filled.CheckCircle
                    else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "null",
                    tint = if(item.isDone) Color.Black.copy(alpha = 0.8f) else Gray
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = item.taskName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
                color = if(item.isDone) Gray else darkgrey,
                textDecoration = if ( item.isDone)TextDecoration.LineThrough else null
            )

            Row {
                IconButton(onClick = {
                   onEditClick()}) {
                    Icon(imageVector = Icons.Default.Edit,
                        contentDescription = "Edit task",
                        tint = Color(0xFF6C757D),
                        modifier = Modifier.size(24.dp))
                }

                IconButton(onClick = { onDeleteClick()}) {
                    Icon(imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Delete task",
                        tint = Color(0xFF6C757D),
                        modifier = Modifier.size(24.dp))
                }
            }
        }
    }
}