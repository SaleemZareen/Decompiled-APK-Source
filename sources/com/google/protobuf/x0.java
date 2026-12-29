package com.google.protobuf;

/* JADX INFO: compiled from: NewInstanceSchemas.java */
/* JADX INFO: loaded from: classes.dex */
final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v0 f9876a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v0 f9877b = new w0();

    static v0 a() {
        return f9876a;
    }

    static v0 b() {
        return f9877b;
    }

    private static v0 c() {
        try {
            return (v0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
