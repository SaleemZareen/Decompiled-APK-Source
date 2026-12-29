package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5695a = c("libcore.io.Memory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f5696b;

    static {
        f5696b = c("org.robolectric.Robolectric") != null;
    }

    static boolean a() {
        return (f5695a == null || f5696b) ? false : true;
    }

    static Class<?> b() {
        return f5695a;
    }

    private static <T> Class<T> c(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
