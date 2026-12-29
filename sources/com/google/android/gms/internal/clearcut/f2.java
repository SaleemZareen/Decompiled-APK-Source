package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d2 f5421a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d2 f5422b = new e2();

    static d2 a() {
        return f5421a;
    }

    static d2 b() {
        return f5422b;
    }

    private static d2 c() {
        try {
            return (d2) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
