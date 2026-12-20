use jni::objects::JClass;
use jni::sys::{jfloat};
use jni::JNIEnv;

/// Smooth punch envelope:
/// - t is normalized animation progress [0, 1]
/// - intensity controls the output amplitude
#[no_mangle]
pub extern "system" fn Java_dev_punchy_NativePunch_curveNative(
    _env: JNIEnv,
    _class: JClass,
    t: jfloat,
    intensity: jfloat,
) -> jfloat {
    let t = (t as f32).clamp(0.0, 1.0);
    let intensity = (intensity as f32).clamp(0.0, 2.0);

    // Fast ease-out toward impact, then smooth recovery.
    let attack = 1.0 - (1.0 - t).powi(3);
    let recovery = (1.0 - t).powi(1);
    let envelope = (attack * recovery).clamp(0.0, 1.0);

    (envelope * intensity) as jfloat
}
