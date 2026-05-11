package com.example.lanmusicplayer.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.lanmusicplayer.data.models.Device
import com.example.lanmusicplayer.data.models.mockDevices

@Composable
fun DevicesScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("局域网设备", style = MaterialTheme.typography.headlineSmall)
            Text("附近可投屏的设备", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(mockDevices) { device ->
            DeviceCard(device = device)
        }
    }
}

@Composable
fun DeviceCard(device: Device) {
    val context = LocalContext.current  // 🔥 在 Composable 作用域获取 Context
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                Icon(Icons.Default.Devices, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = device.name, style = MaterialTheme.typography.bodyLarge)
                    Text(text = device.ip, style = MaterialTheme.typography.bodySmall)
                    Text(text = device.type, style = MaterialTheme.typography.labelSmall)
                }
            }
            Button(onClick = {
                Toast.makeText(context, "连接 ${device.name} (功能开发中)", Toast.LENGTH_SHORT).show()
            }) {
                Text("投屏")
            }
        }
    }
}