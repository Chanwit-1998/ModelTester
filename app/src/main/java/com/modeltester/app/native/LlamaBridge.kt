package com.modeltester.app.native

import android.content.Context
import android.util.Log
import java.io.File
import java.io.FileOutputStream

object LlamaBridge {
    private const val TAG = "LlamaBridge"
    private var binariesReady = false
    private var binDir: File? = null

    fun ensureBinaries(context: Context): Boolean {
        if (binariesReady && binDir?.exists() == true) return true
        return try {
            val dir = File(context.filesDir, "llama-bin")
            if (!dir.exists()) dir.mkdirs()

            val assets = context.assets
            val names = listOf("llama-cli", "llama-completion", "llama-bench")
            for (name in names) {
                val out = File(dir, name)
                if (!out.exists() || out.length() == 0L) {
                    assets.open("bin/$name").use { input ->
                        FileOutputStream(out).use { output -> input.copyTo(output) }
                    }
                    out.setExecutable(true, false)
                }
            }
            binDir = dir
            binariesReady = true
            Log.i(TAG, "Binaries ready at ${dir.absolutePath}")
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to extract binaries", e)
            false
        }
    }

    fun getVersion(): String {
        return try {
            "llama.cpp b12032 (Android arm64)"
        } catch (e: Exception) {
            "Native not ready"
        }
    }

    fun isReady(): Boolean = binariesReady

    fun getBinDir(): File? = binDir

    fun runCompletion(
        context: Context,
        modelPath: String,
        prompt: String,
        threads: Int = 4,
        nPredict: Int = 256,
        ctxSize: Int = 2048
    ): String {
        if (!ensureBinaries(context)) return "ERROR: binaries not ready"
        val bin = File(binDir, "llama-completion")
        if (!bin.exists()) return "ERROR: llama-completion not found"

        return try {
            val cmd = listOf(
                bin.absolutePath,
                "-m", modelPath,
                "-t", threads.toString(),
                "-c", ctxSize.toString(),
                "-n", nPredict.toString(),
                "--temp", "0.1",
                "-p", prompt,
                "--no-display-prompt"
            )
            val pb = ProcessBuilder(cmd)
            pb.directory(binDir)
            pb.redirectErrorStream(true)
            // Set library path if .so are extracted later
            val env = pb.environment()
            env["LD_LIBRARY_PATH"] = binDir?.absolutePath ?: ""
            val proc = pb.start()
            val output = proc.inputStream.bufferedReader().readText()
            proc.waitFor()
            output.trim()
        } catch (e: Exception) {
            Log.e(TAG, "runCompletion failed", e)
            "ERROR: ${e.message}"
        }
    }
}
