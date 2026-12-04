# Keep JNI classes
-keep class com.modeltester.app.native.** { *; }
-keepclassmembers class * {
    native <methods>;
}
