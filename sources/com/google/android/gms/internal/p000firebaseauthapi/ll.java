package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ll {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f5967b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f5966a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f5967b = cls2 != null;
    }

    static boolean a() {
        return (f5966a == null || f5967b) ? false : true;
    }

    static Class<?> b() {
        return f5966a;
    }
}
