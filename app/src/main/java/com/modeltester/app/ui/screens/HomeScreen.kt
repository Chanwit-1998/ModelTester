package com.modeltester.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ModelTester",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "ระบบเทสโมเดล GGUF บนเครื่อง",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        InfoCard(
            title = "สถานะระบบ",
            content = "ยังไม่ได้โหลดโมเดล\nรองรับเฉพาะ arm64-v8a"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "โหมดที่รองรับ",
            content = "• Benchmark (ความเร็ว + ความแม่นยำ)\n• Coding (เขียนโค้ดจริง)\n• Debug (หาบั๊ก + แก้โค้ด)"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoCard(
            title = "คำแนะนำ",
            content = "1. ไปที่หน้าตั้งค่าเพื่อเลือกไฟล์ .gguf\n2. เลือกโหมดเทสที่ต้องการ\n3. กดเริ่มเทสแล้วรอผลลัพธ์"
        )
    }
}

@Composable
private fun InfoCard(title: String, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
