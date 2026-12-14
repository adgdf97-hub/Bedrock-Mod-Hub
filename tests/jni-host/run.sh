#!/usr/bin/env bash
# Loads the host-built libbmh_jni.so in a real JVM and calls both JNI functions.
set -euo pipefail
cd "$(dirname "$0")/../.."
cargo build --release -p bmh-jni
OUT=$(mktemp -d)
javac -d "$OUT" tests/jni-host/com/bedrockmodhub/app/NativeBridge.java
java -cp "$OUT" com.bedrockmodhub.app.NativeBridge "$PWD/target/release/libbmh_jni.so"
