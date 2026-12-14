# Bedrock Mod Hub

Android manager for Minecraft Bedrock add-ons. Rust engine + Kotlin UI + JNI. Target ABI: armeabi-v7a.

## Layout
- `engine/bmh-core` pure Rust engine (no JNI)
- `engine/bmh-jni` thin JNI bridge (cdylib `libbmh_jni.so`)
- `android/` Kotlin app (Gradle)
- `tests/jni-host/` loads the library in a real JVM and calls the JNI functions

## Phase 1 status
- cargo test: passing
- JNI test in a JVM (host): passing
- `cargo check --target armv7-linux-androideabi`: passing
- APK build: via GitHub Actions (.github/workflows/android.yml)
