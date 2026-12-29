package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r0<?> f5499a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r0<?> f5500b = a();

    private static r0<?> a() {
        try {
            return (r0) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static r0<?> b() {
        return f5499a;
    }

    static r0<?> c() {
        r0<?> r0Var = f5500b;
        if (r0Var != null) {
            return r0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
