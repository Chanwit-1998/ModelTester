#include <jni.h>
#include <android/log.h>
#include <string>

#define LOG_TAG "ModelTesterJNI"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

extern "C" {

JNIEXPORT jstring JNICALL
Java_com_modeltester_app_native_LlamaBridge_getVersion(JNIEnv *env, jobject /* this */) {
    LOGI("getVersion called");
    return env->NewStringUTF("ModelTester Native 0.1.0 (placeholder)");
}

JNIEXPORT jboolean JNICALL
Java_com_modeltester_app_native_LlamaBridge_isReady(JNIEnv *env, jobject /* this */) {
    // TODO: check if llama.cpp is loaded
    return JNI_FALSE;
}

JNIEXPORT jstring JNICALL
Java_com_modeltester_app_native_LlamaBridge_loadModel(JNIEnv *env, jobject /* this */, jstring modelPath) {
    const char *path = env->GetStringUTFChars(modelPath, nullptr);
    LOGI("loadModel: %s", path);
    // TODO: integrate llama.cpp load
    env->ReleaseStringUTFChars(modelPath, path);
    return env->NewStringUTF("NOT_IMPLEMENTED");
}

} // extern "C"
