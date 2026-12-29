package com.google.protobuf;

/* JADX INFO: compiled from: MapFieldSchemas.java */
/* JADX INFO: loaded from: classes.dex */
final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l0 f9820a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l0 f9821b = new m0();

    static l0 a() {
        return f9820a;
    }

    static l0 b() {
        return f9821b;
    }

    private static l0 c() {
        try {
            return (l0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
