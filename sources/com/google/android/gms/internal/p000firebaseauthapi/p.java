package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f6027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f6028b;

    static {
        o oVar;
        try {
            oVar = (o) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            oVar = null;
        }
        f6027a = oVar;
        f6028b = new o();
    }

    static o a() {
        return f6027a;
    }

    static o b() {
        return f6028b;
    }
}
