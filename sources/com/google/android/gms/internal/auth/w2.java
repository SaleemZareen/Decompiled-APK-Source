package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v2 f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v2 f5363b;

    static {
        v2 v2Var;
        try {
            v2Var = (v2) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            v2Var = null;
        }
        f5362a = v2Var;
        f5363b = new v2();
    }

    static v2 a() {
        return f5362a;
    }

    static v2 b() {
        return f5363b;
    }
}
