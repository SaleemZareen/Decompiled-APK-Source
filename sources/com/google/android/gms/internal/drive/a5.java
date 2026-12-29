package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y4 f5569a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y4 f5570b = new z4();

    static y4 a() {
        return f5569a;
    }

    static y4 b() {
        return f5570b;
    }

    private static y4 c() {
        try {
            return (y4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
