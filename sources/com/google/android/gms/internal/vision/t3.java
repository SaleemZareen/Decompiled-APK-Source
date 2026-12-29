package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r3 f6636a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r3 f6637b = new u3();

    static r3 a() {
        return f6636a;
    }

    static r3 b() {
        return f6637b;
    }

    private static r3 c() {
        try {
            return (r3) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
