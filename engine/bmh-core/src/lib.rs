//! Bedrock Mod Hub core engine (pure Rust, no JNI dependency).

/// Engine version.
pub fn version() -> &'static str {
    env!("CARGO_PKG_VERSION")
}

/// ABI the engine was actually compiled for.
pub fn abi() -> &'static str {
    if cfg!(target_arch = "arm") {
        "armeabi-v7a"
    } else if cfg!(target_arch = "aarch64") {
        "arm64-v8a"
    } else if cfg!(target_arch = "x86_64") {
        "x86_64"
    } else {
        "other"
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn version_is_not_empty() {
        assert!(!version().is_empty());
    }

    #[test]
    fn abi_is_known() {
        assert!(["armeabi-v7a", "arm64-v8a", "x86_64", "other"].contains(&abi()));
    }
}
