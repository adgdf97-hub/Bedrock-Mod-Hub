package com.bedrockmodhub.app

import android.app.Activity
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

/** Phase 1 screen: proves the Kotlin -> JNI -> Rust link works on the device. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = try {
            val version = NativeBridge.nativeVersion()
            val abi = NativeBridge.nativeAbi()
            "Bedrock Mod Hub\n\nRust engine linked: OK\nengine version: $version\n" +
                "engine ABI: $abi\ndevice ABIs: ${Build.SUPPORTED_ABIS.joinToString()}"
        } catch (e: UnsatisfiedLinkError) {
            "Rust engine link FAILED\n\n${e.message}"
        }

        val view = TextView(this).apply {
            this.text = text
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#1B1B1F"))
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }
        setContentView(view)
    }
}
