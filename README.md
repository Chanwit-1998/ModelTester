# ModelTester

แอป Android สำหรับทดสอบโมเดล GGUF บนเครื่อง (On-device LLM Testing)

## คุณสมบัติปัจจุบัน

- UI Jetpack Compose + Material 3 (5 หน้า)
- File Picker เลือกไฟล์ .gguf
- บันทึกการตั้งค่า (path / threads / context)
- Adaptive Icon
- Native JNI placeholder พร้อมโครงสร้างเชื่อม llama.cpp
- GitHub Actions Build APK (Debug + Release)

## โครงสร้างสำคัญ

```
app/src/main/
├── java/com/modeltester/app/
│   ├── MainActivity.kt
│   ├── native/LlamaBridge.kt
│   ├── ui/ ...
│   └── util/ModelPreferences.kt
├── cpp/
│   ├── CMakeLists.txt
│   └── jni_bridge.cpp
└── res/
```

## วิธีอัปโหลด GitHub + Build APK

1. สร้าง repo ใหม่บน GitHub ชื่อ `ModelTester`
2. แตก ZIP นี้แล้ว push ทั้งโฟลเดอร์ขึ้น
3. ไปที่แท็บ **Actions** → รัน workflow **Build APK**
4. ดาวน์โหลด APK จาก Artifacts

## ขั้นตอนถัดไป (เชื่อม llama.cpp จริง)

```bash
cd app/src/main/cpp
git submodule add https://github.com/ggml-org/llama.cpp.git llama.cpp
```

จากนั้นแก้ `CMakeLists.txt` ตามคอมเมนต์ที่มีอยู่ และขยาย `jni_bridge.cpp`

## หมายเหตุ

- รองรับเฉพาะ **arm64-v8a**
- แนะนำโมเดลขนาด 0.5B–2B
- ยังไม่สามารถรัน inference จริงได้จนกว่าจะเชื่อม llama.cpp
