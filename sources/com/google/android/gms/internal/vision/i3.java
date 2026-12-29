package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f6575a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g3 f6576b = new f3();

    static g3 a() {
        return f6575a;
    }

    static g3 b() {
        return f6576b;
    }

    private static g3 c() {
        try {
            return (g3) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
