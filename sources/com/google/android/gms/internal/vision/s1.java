package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r1<?> f6625a = new q1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r1<?> f6626b = c();

    static r1<?> a() {
        return f6625a;
    }

    static r1<?> b() {
        r1<?> r1Var = f6626b;
        if (r1Var != null) {
            return r1Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    private static r1<?> c() {
        try {
            return (r1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
