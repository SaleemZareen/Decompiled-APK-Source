package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k5 f5625a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k5 f5626b = new l5();

    static k5 a() {
        return f5625a;
    }

    static k5 b() {
        return f5626b;
    }

    private static k5 c() {
        try {
            return (k5) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
