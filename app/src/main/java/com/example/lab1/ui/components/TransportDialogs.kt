package com.example.lab1.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab1.CarItem
import com.example.lab1.MotorcycleItem
import com.example.lab1.db.ManufacturerEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ManufacturerDropdown(
    manufacturers: List<ManufacturerEntity>,
    selected: ManufacturerEntity?,
    onSelect: (ManufacturerEntity) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected?.let { "${it.name} (${it.country})" } ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text("Бренд") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            manufacturers.forEach { manufacturer ->
                DropdownMenuItem(
                    text = { Text("${manufacturer.name} (${manufacturer.country})") },
                    onClick = {
                        onSelect(manufacturer)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun CarDialog(
    car: CarItem? = null,
    manufacturers: List<ManufacturerEntity>,
    onDismiss: () -> Unit,
    onSave: (carId: Long?, manufacturerId: Long, model: String, color: String, year: Int) -> Unit
) {
    val isEdit = car != null
    var selectedManufacturer by remember {
        mutableStateOf(
            manufacturers.firstOrNull { it.id == car?.manufacturerId }
                ?: manufacturers.firstOrNull()
        )
    }
    var model by remember { mutableStateOf(car?.model ?: "") }
    var color by remember { mutableStateOf(car?.color ?: "") }
    var yearText by remember { mutableStateOf(car?.year?.toString() ?: "2023") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isEdit) "Редагувати Автомобіль" else "Додати Автомобіль") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ManufacturerDropdown(
                    manufacturers = manufacturers,
                    selected = selectedManufacturer,
                    onSelect = { selectedManufacturer = it }
                )
                OutlinedTextField(
                    value = model,
                    onValueChange = { model = it },
                    label = { Text("Модель") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = color,
                    onValueChange = { color = it },
                    label = { Text("Колір") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = yearText,
                    onValueChange = { yearText = it },
                    label = { Text("Рік") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val m = selectedManufacturer ?: return@TextButton
                    if (model.isNotBlank()) {
                        onSave(car?.dbId, m.id, model, color, yearText.toIntOrNull() ?: 2023)
                    }
                },
                enabled = selectedManufacturer != null
            ) {
                Text(if (isEdit) "Зберегти" else "Додати")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Скасувати") }
        }
    )
}

@Composable
fun MotorcycleDialog(
    moto: MotorcycleItem? = null,
    manufacturers: List<ManufacturerEntity>,
    onDismiss: () -> Unit,
    onSave: (motoId: Long?, manufacturerId: Long, model: String, engineVolume: Int, type: String) -> Unit
) {
    val isEdit = moto != null
    var selectedManufacturer by remember {
        mutableStateOf(
            manufacturers.firstOrNull { it.id == moto?.manufacturerId }
                ?: manufacturers.firstOrNull()
        )
    }
    var model by remember { mutableStateOf(moto?.model ?: "") }
    var engineText by remember { mutableStateOf(moto?.engineVolume?.toString() ?: "600") }
    var type by remember { mutableStateOf(moto?.type ?: "Sportbike") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isEdit) "Редагувати Мотоцикл" else "Додати Мотоцикл") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ManufacturerDropdown(
                    manufacturers = manufacturers,
                    selected = selectedManufacturer,
                    onSelect = { selectedManufacturer = it }
                )
                OutlinedTextField(
                    value = model,
                    onValueChange = { model = it },
                    label = { Text("Модель") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = engineText,
                    onValueChange = { engineText = it },
                    label = { Text("Об'єм (см³)") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = type,
                    onValueChange = { type = it },
                    label = { Text("Тип") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val m = selectedManufacturer ?: return@TextButton
                    if (model.isNotBlank()) {
                        onSave(moto?.dbId, m.id, model, engineText.toIntOrNull() ?: 600, type)
                    }
                },
                enabled = selectedManufacturer != null
            ) {
                Text(if (isEdit) "Зберегти" else "Додати")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Скасувати") }
        }
    )
}

@Composable
fun ManufacturerDialog(
    manufacturer: ManufacturerEntity? = null,
    onDismiss: () -> Unit,
    onSave: (id: Long?, name: String, country: String) -> Unit
) {
    val isEdit = manufacturer != null
    var name by remember { mutableStateOf(manufacturer?.name ?: "") }
    var country by remember { mutableStateOf(manufacturer?.country ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isEdit) "Редагувати Бренд" else "Додати Бренд") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Назва бренду") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = country,
                    onValueChange = { country = it },
                    label = { Text("Країна") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isNotBlank()) {
                        onSave(manufacturer?.id, name, country)
                    }
                }
            ) {
                Text(if (isEdit) "Зберегти" else "Додати")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Скасувати") }
        }
    )
}

@Composable
fun DeleteConfirmDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Видалити", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Скасувати") }
        }
    )
}
