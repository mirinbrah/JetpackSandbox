package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SandboxScreen()
                }
            }
        }
    }

    @Composable
    fun SandboxScreen() {
        //Переменные состояний
        var textValue by remember { mutableStateOf("") }
        var isChecked by remember { mutableStateOf(false) }

        // Column, колонка элементов
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()) // Разрешаем прокрутку экрана
                .padding(16.dp), // Делаем отступы от краев телефона
            verticalArrangement = Arrangement.spacedBy(16.dp), // Автоматические отступы между всеми элементами
            horizontalAlignment = Alignment.CenterHorizontally // Центрируем всё по горизонтали
        ) {

            Text("Песочница", fontSize = 28.sp)

            HorizontalDivider() // Линия-разделитель

            OutlinedTextField(
                value = textValue,
                onValueChange = { textValue = it }, // Сохранение ввода
                label = { Text("Введи любой текст") }
            )

            Text("Ты ввел: $textValue", fontSize = 18.sp)

            //Строка
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { isChecked = it }
                )
                Text("Галочка: ${if (isChecked) "ВКЛ" else "ВЫКЛ"}")
            }

            //Кнопка
            Button(
                onClick = {
                    // Действие при нажатии: очищаем текст и снимаем галочку
                    textValue = ""
                    isChecked = false
                }
            ) {
                Text("Сбросить всё")
            }

            HorizontalDivider()

            Text("Можно расширять вниз", color = MaterialTheme.colorScheme.primary)



        }

    }
}


