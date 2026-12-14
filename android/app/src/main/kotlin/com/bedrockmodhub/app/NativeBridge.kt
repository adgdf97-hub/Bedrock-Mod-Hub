package com.bedrockmodhub.app

/** Thin JNI wrapper around the Rust engine (libbmh_jni.so). */
object NativeBridge {
    init {
        System.loadLibrary("bmh_jni")
    }

    external fun nativeVersion(): String
    external fun nativeAbi(): String
}
