package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c7 f6304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c7 f6305b;

    static {
        c7 c7Var;
        try {
            c7Var = (c7) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c7Var = null;
        }
        f6304a = c7Var;
        f6305b = new c7();
    }

    static c7 a() {
        return f6304a;
    }

    static c7 b() {
        return f6305b;
    }
}
