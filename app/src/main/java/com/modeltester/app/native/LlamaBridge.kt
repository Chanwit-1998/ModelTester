package com.modeltester.app.native

object LlamaBridge {
    init {
        try {
            System.loadLibrary("modeltester_jni")
        } catch (e: UnsatisfiedLinkError) {
            e.printStackTrace()
        }
    }

    external fun getVersion(): String
    external fun isReady(): Boolean
    external fun loadModel(modelPath: String): String
}
