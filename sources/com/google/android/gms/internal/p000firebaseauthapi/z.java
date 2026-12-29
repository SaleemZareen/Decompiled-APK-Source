package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f6188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f6189b;

    static {
        y yVar;
        try {
            yVar = (y) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            yVar = null;
        }
        f6188a = yVar;
        f6189b = new y();
    }

    static y a() {
        return f6188a;
    }

    static y b() {
        return f6189b;
    }
}
