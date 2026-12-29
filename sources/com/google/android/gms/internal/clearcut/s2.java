package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q2 f5484a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q2 f5485b = new r2();

    static q2 a() {
        return f5484a;
    }

    static q2 b() {
        return f5485b;
    }

    private static q2 c() {
        try {
            return (q2) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
