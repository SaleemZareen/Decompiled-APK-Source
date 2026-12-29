package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5629a = a();

    private static Class<?> a() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static o3 b() {
        if (f5629a != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return o3.f5634a;
    }

    private static final o3 c(String str) throws Exception {
        return (o3) f5629a.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
    }
}
