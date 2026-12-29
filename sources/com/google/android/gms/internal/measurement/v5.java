package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t5<?> f6484a = new u5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t5<?> f6485b;

    static {
        t5<?> t5Var;
        try {
            t5Var = (t5) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            t5Var = null;
        }
        f6485b = t5Var;
    }

    static t5<?> a() {
        return f6484a;
    }

    static t5<?> b() {
        t5<?> t5Var = f6485b;
        if (t5Var != null) {
            return t5Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
