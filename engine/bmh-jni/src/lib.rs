//! JNI bridge: thin layer only. All logic lives in bmh-core.
use jni::objects::JObject;
use jni::sys::jstring;
use jni::JNIEnv;

fn to_jstring(env: &mut JNIEnv, s: &str) -> jstring {
    match env.new_string(s) {
        Ok(js) => js.into_raw(),
        Err(_) => std::ptr::null_mut(),
    }
}

#[no_mangle]
pub extern "system" fn Java_com_bedrockmodhub_app_NativeBridge_nativeVersion<'l>(
    mut env: JNIEnv<'l>,
    _this: JObject<'l>,
) -> jstring {
    to_jstring(&mut env, bmh_core::version())
}

#[no_mangle]
pub extern "system" fn Java_com_bedrockmodhub_app_NativeBridge_nativeAbi<'l>(
    mut env: JNIEnv<'l>,
    _this: JObject<'l>,
) -> jstring {
    to_jstring(&mut env, bmh_core::abi())
}
