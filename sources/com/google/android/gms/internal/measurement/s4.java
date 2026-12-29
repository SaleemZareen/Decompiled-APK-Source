package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f6442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f6443b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f6442a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f6443b = cls2 != null;
    }

    static boolean a() {
        return (f6442a == null || f6443b) ? false : true;
    }

    static Class<?> b() {
        return f6442a;
    }
}
