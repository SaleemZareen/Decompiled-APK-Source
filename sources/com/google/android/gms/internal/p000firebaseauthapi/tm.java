package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class tm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final rm<?> f6092a = new sm();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final rm<?> f6093b;

    static {
        rm<?> rmVar;
        try {
            rmVar = (rm) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            rmVar = null;
        }
        f6093b = rmVar;
    }

    static rm<?> a() {
        return f6092a;
    }

    static rm<?> b() {
        rm<?> rmVar = f6093b;
        if (rmVar != null) {
            return rmVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
