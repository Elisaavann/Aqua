package com.vibecoding.aquatrack.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vibecoding.aquatrack.data.WaterIntake
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MainScreen(vm: WaterViewModel = viewModel(factory = WaterViewModelFactory(LocalContext.current.applicationContext))) {
    val items by vm.items.collectAsStateWithLifecycle()
    val total by vm.dailyTotal.collectAsStateWithLifecycle()
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = "Сегодня: ${total} мл", style = MaterialTheme.typography.titleLarge)
            var input by remember { mutableStateOf(250) }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = input.toString(),
                    onValueChange = { v -> input = v.toIntOrNull() ?: input },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Миллилитры") },
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = { vm.add(input) }) { Text("Добавить") }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Записи", style = MaterialTheme.typography.titleMedium)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items) { item ->
                    WaterItem(item = item, onRemove = { vm.remove(item) })
                }
            }
        }
    }
}

@Composable
fun WaterItem(item: WaterIntake, onRemove: () -> Unit) {
    val df = SimpleDateFormat("HH:mm", Locale.getDefault())
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = "${item.amountMl} мл")
        Text(text = df.format(Date(item.timestamp)))
        Button(onClick = onRemove) { Text("Удалить") }
    }
}

class WaterViewModelFactory(private val appContext: android.content.Context) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return WaterViewModel(appContext as android.app.Application) as T
    }
}
