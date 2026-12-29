package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n7 f6408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n7 f6409b;

    static {
        n7 n7Var;
        try {
            n7Var = (n7) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            n7Var = null;
        }
        f6408a = n7Var;
        f6409b = new n7();
    }

    static n7 a() {
        return f6408a;
    }

    static n7 b() {
        return f6409b;
    }
}
