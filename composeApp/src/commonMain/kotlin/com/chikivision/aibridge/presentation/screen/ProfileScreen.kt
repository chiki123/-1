package com.chikivision.aibridge.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    // === State ===
    var surname by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var patronymic by remember { mutableStateOf("") }
    var age by remember { mutableStateOf(18f) }
    var phoneNumber by remember { mutableStateOf("") }
    val genderOptions = listOf("Мужской", "Женский")
    var selectedGender by remember { mutableStateOf(genderOptions[0]) }
    var isAgreed by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Анкета") }) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Scrollable content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // === Input Fields ===
                InputField(label = "Фамилия", value = surname, onValueChange = { surname = it })
                InputField(label = "Имя", value = name, onValueChange = { name = it })
                InputField(label = "Отчество", value = patronymic, onValueChange = { patronymic = it })

                HorizontalDivider()

                // === Age ===
                Text(text = "Возраст: ${age.toInt()}", style = MaterialTheme.typography.titleMedium)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalIconButton(onClick = { if (age > 0) age -= 1f }) {
                        Icon(Icons.Default.Clear, contentDescription = "Decrease")
                    }

                    Slider(
                        value = age,
                        onValueChange = { age = it },
                        valueRange = 0f..100f,
                        modifier = Modifier.weight(1f)
                    )

                    FilledTonalIconButton(onClick = { if (age < 100) age += 1f }) {
                        Icon(Icons.Default.Add, contentDescription = "Increase")
                    }
                }

                HorizontalDivider()

                // === Phone Number ===
                val phoneColor = if (phoneNumber.length == 11) Color.Green else Color.Red

                Text(text = "Номер телефона", style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = {
                        if (it.length <= 11 && it.all { char -> char.isDigit() }) phoneNumber = it
                    },
                    label = { Text("Введите номер (11 цифр)") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = LocalTextStyle.current.copy(color = phoneColor),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true
                )

                HorizontalDivider()

                // === Gender ===
                Text(text = "Пол", style = MaterialTheme.typography.titleMedium)
                Column {
                    genderOptions.forEach { text ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .selectable(
                                    selected = (text == selectedGender),
                                    onClick = { selectedGender = text },
                                    role = Role.RadioButton
                                )
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (text == selectedGender),
                                onClick = null
                            )
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(start = 16.dp)
                            )
                        }
                    }
                }

                HorizontalDivider()

                // === Agreement ===
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Согласие с условиями", style = MaterialTheme.typography.bodyLarge)
                    Switch(
                        checked = isAgreed,
                        onCheckedChange = { isAgreed = it }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // === Submit Button ===
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = {
                        println(
                            "Form Submitted: $surname $name $patronymic, Phone: $phoneNumber, Age: ${age.toInt()}, Gender: $selectedGender"
                        )
                    },
                    modifier = Modifier.defaultMinSize(minWidth = 150.dp, minHeight = 50.dp),
                    enabled = isAgreed
                ) {
                    Text("Отправить") // كلمة "الارسال" بالروسية
                }
            }
        }
    }
}

@Composable
fun InputField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
    }
}

@Composable
fun HorizontalDivider() {
    Divider(color = Color.LightGray, thickness = 1.dp)
}
