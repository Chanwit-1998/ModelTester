package com.modeltester.app.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.modeltester.app.native.LlamaBridge
import com.modeltester.app.util.ModelPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val prefs = remember { ModelPreferences(context) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var modelPath by remember { mutableStateOf(prefs.modelPath) }
    var threads by remember { mutableStateOf(prefs.threads.toString()) }
    var contextSize by remember { mutableStateOf(prefs.contextSize.toString()) }
    var nativeVersion by remember { mutableStateOf("กำลังเตรียม...") }
    var statusMsg by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val ok = LlamaBridge.ensureBinaries(context)
            nativeVersion = if (ok) LlamaBridge.getVersion() else "Binary ยังไม่พร้อม"
        }
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            statusMsg = "กำลังนำเข้าโมเดล..."
            val result = withContext(Dispatchers.IO) {
                try {
                    val modelsDir = File(context.filesDir, "models")
                    if (!modelsDir.exists()) modelsDir.mkdirs()
                    val name = "model_${System.currentTimeMillis()}.gguf"
                    val dest = File(modelsDir, name)
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        FileOutputStream(dest).use { output -> input.copyTo(output) }
                    }
                    dest.absolutePath
                } catch (e: Exception) {
                    null
                }
            }
            if (result != null) {
                modelPath = result
                prefs.modelPath = result
                statusMsg = "นำเข้าโมเดลสำเร็จ"
                snackbarHostState.showSnackbar("นำเข้าโมเดลเรียบร้อย")
            } else {
                statusMsg = "นำเข้าไม่สำเร็จ"
                snackbarHostState.showSnackbar("นำเข้าโมเดลล้มเหลว")
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "ตั้งค่า",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Engine: $nativeVersion",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (statusMsg.isNotEmpty()) {
            Text(
                text = statusMsg,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("โมเดล GGUF", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = modelPath.ifEmpty { "ยังไม่ได้เลือกโมเดล" },
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        filePickerLauncher.launch(arrayOf("*/*"))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("นำเข้าไฟล์ .gguf")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("พารามิเตอร์", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = threads,
                    onValueChange = { threads = it.filter { c -> c.isDigit() } },
                    label = { Text("Threads (แนะนำ 4)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = contextSize,
                    onValueChange = { contextSize = it.filter { c -> c.isDigit() } },
                    label = { Text("Context Size (แนะนำ 2048)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                prefs.modelPath = modelPath
                prefs.threads = threads.toIntOrNull() ?: 4
                prefs.contextSize = contextSize.toIntOrNull() ?: 2048
                scope.launch {
                    snackbarHostState.showSnackbar("บันทึกการตั้งค่าแล้ว")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("บันทึกการตั้งค่า")
        }

        Spacer(modifier = Modifier.height(16.dp))
        SnackbarHost(hostState = snackbarHostState)
    }
}
