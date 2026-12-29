package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s1 f5350a = new t1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1 f5351b;

    static {
        s1 s1Var;
        try {
            s1Var = (s1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s1Var = null;
        }
        f5351b = s1Var;
    }

    static s1 a() {
        s1 s1Var = f5351b;
        if (s1Var != null) {
            return s1Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static s1 b() {
        return f5350a;
    }
}
