package com.bedrockmodhub.app;

// Host-side mirror of the Kotlin `object NativeBridge` (same JNI signatures).
public class NativeBridge {
    public native String nativeVersion();
    public native String nativeAbi();

    public static void main(String[] args) {
        System.load(args[0]);
        NativeBridge b = new NativeBridge();
        String v = b.nativeVersion();
        String abi = b.nativeAbi();
        System.out.println("version=" + v + " abi=" + abi);
        if (v == null || v.isEmpty() || abi == null || abi.isEmpty()) System.exit(1);
    }
}
