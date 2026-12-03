package com.example.lab1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab1.CarItem
import com.example.lab1.MainViewModel
import com.example.lab1.MotorcycleItem
import com.example.lab1.PopularBrandsItem
import com.example.lab1.interfaces.DialogState
import com.example.lab1.ui.components.CarDialog
import com.example.lab1.ui.components.CarItemView
import com.example.lab1.ui.components.DeleteConfirmDialog
import com.example.lab1.ui.components.ManufacturerDialog
import com.example.lab1.ui.components.MotorcycleDialog
import com.example.lab1.ui.components.MotorcycleItemView
import com.example.lab1.ui.components.PopularBrandsHorizontalView

@Composable
fun HomeScreen4(
    modifier: Modifier = Modifier,
    onPrevClick: () -> Unit,
    viewModel: MainViewModel = viewModel()
) {
    val itemsList by viewModel.items.collectAsState()
    val manufacturers by viewModel.manufacturers.collectAsState()
    val activeDialog by viewModel.activeDialog.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "База даних (Room CRUD)",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AddEntityButton("Авто", MaterialTheme.colorScheme.primary) {
                viewModel.openDialog(DialogState.CarForm())
            }
            AddEntityButton("Мото", MaterialTheme.colorScheme.secondary) {
                viewModel.openDialog(DialogState.MotoForm())
            }
            AddEntityButton("Бренд", MaterialTheme.colorScheme.tertiary) {
                viewModel.openDialog(DialogState.ManufacturerForm())
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(items = itemsList, key = { it.id }) { currentItem ->
                when (currentItem) {
                    is CarItem -> CarItemView(
                        car = currentItem,
                        onEdit = { viewModel.openDialog(DialogState.CarForm(it)) },
                        onDelete = viewModel::deleteVehicle
                    )
                    is MotorcycleItem -> MotorcycleItemView(
                        moto = currentItem,
                        onEdit = { viewModel.openDialog(DialogState.MotoForm(it)) },
                        onDelete = viewModel::deleteVehicle
                    )
                    is PopularBrandsItem -> PopularBrandsHorizontalView(
                        popularBrands = currentItem,
                        onEditBrandClick = { viewModel.openDialog(DialogState.ManufacturerForm(it)) },
                        onDeleteBrandClick = viewModel::deleteManufacturer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onPrevClick,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Previous screen")
        }
    }

    when (val dialog = activeDialog) {
        is DialogState.CarForm -> CarDialog(
            car = dialog.car,
            manufacturers = manufacturers,
            onDismiss = viewModel::dismissDialog,
            onSave = viewModel::saveCar
        )
        is DialogState.MotoForm -> MotorcycleDialog(
            moto = dialog.moto,
            manufacturers = manufacturers,
            onDismiss = viewModel::dismissDialog,
            onSave = viewModel::saveMoto
        )
        is DialogState.ManufacturerForm -> ManufacturerDialog(
            manufacturer = dialog.manufacturer,
            onDismiss = viewModel::dismissDialog,
            onSave = viewModel::saveManufacturer
        )
        is DialogState.ConfirmDelete -> DeleteConfirmDialog(
            title = dialog.title,
            message = dialog.message,
            onDismiss = viewModel::dismissDialog,
            onConfirm = { viewModel.confirmDeleteAction(dialog.action) }
        )
        null -> {}
    }
}

@Composable
private fun RowScope.AddEntityButton(
    label: String,
    containerColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.weight(1f),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor)
    ) {
        Icon(Icons.Default.Add, contentDescription = null)
        Spacer(modifier = Modifier.width(4.dp))
        Text(label)
    }
}
