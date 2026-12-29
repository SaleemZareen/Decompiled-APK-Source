package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p3<?> f5655a = new q3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p3<?> f5656b = a();

    private static p3<?> a() {
        try {
            return (p3) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static p3<?> b() {
        return f5655a;
    }

    static p3<?> c() {
        p3<?> p3Var = f5656b;
        if (p3Var != null) {
            return p3Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
