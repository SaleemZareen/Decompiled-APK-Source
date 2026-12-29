package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f5275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g3 f5276b;

    static {
        g3 g3Var;
        try {
            g3Var = (g3) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            g3Var = null;
        }
        f5275a = g3Var;
        f5276b = new g3();
    }

    static g3 a() {
        return f5275a;
    }

    static g3 b() {
        return f5276b;
    }
}
