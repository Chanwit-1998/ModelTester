package com.modeltester.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CodingScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Coding Test",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "ทดสอบการเขียนโค้ด (Python / Bash / Kotlin / C++)",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("โหมดนี้จะรันโค้ดที่โมเดลสร้างใน sandbox")
                Spacer(modifier = Modifier.height(8.dp))
                Text("• Python (exec จริง)")
                Text("• Bash (exec จริง)")
                Text("• C++ (compile + run)")
                Text("• Kotlin / Compose (ตรวจโครงสร้าง)")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { /* TODO: connect native */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("เริ่ม Coding Test")
        }
    }
}
