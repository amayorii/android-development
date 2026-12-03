package com.example.lab1.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab1.CarItem
import com.example.lab1.MotorcycleItem
import com.example.lab1.PopularBrandsItem
import com.example.lab1.db.ManufacturerEntity

@Composable
private fun TransportCard(
    title: String,
    subtitle: String,
    containerColor: Color,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Редагувати",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Видалити",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun CarItemView(
    car: CarItem,
    onEdit: (CarItem) -> Unit,
    onDelete: (Long, Long, String) -> Unit
) {
    TransportCard(
        title = "${car.brand} ${car.model}",
        subtitle = "Колір: ${car.color} • Рік: ${car.year}",
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        onEdit = { onEdit(car) },
        onDelete = { onDelete(car.dbId, car.manufacturerId, "${car.brand} ${car.model}") }
    )
}

@Composable
fun MotorcycleItemView(
    moto: MotorcycleItem,
    onEdit: (MotorcycleItem) -> Unit,
    onDelete: (Long, Long, String) -> Unit
) {
    TransportCard(
        title = "Мотоцикл: ${moto.brand} ${moto.model}".trim(),
        subtitle = "Тип: ${moto.type} • ${moto.engineVolume} см³",
        containerColor = MaterialTheme.colorScheme.secondaryContainer,
        onEdit = { onEdit(moto) },
        onDelete = { onDelete(moto.dbId, moto.manufacturerId, "Мотоцикл ${moto.brand} ${moto.model}".trim()) }
    )
}

@Composable
fun PopularBrandsHorizontalView(
    popularBrands: PopularBrandsItem,
    onEditBrandClick: (ManufacturerEntity) -> Unit,
    onDeleteBrandClick: (ManufacturerEntity) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = "Виробники / Бренди (${popularBrands.brands.size}):",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = popularBrands.brands, key = { it.id }) { brand ->
                AssistChip(
                    onClick = { onEditBrandClick(brand) },
                    label = { Text(text = "${brand.name} (${brand.country})") },
                    trailingIcon = {
                        IconButton(
                            onClick = { onDeleteBrandClick(brand) },
                            modifier = Modifier.padding(0.dp)
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Видалити",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                )
            }
        }
    }
}
