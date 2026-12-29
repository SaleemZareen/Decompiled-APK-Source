package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ym implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ym f6187a = new ym();

    private ym() {
    }

    public static ym b() {
        return f6187a;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r
    public final q a(Class<?> cls) {
        if (!cn.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (q) cn.v(cls.asSubclass(cn.class)).o(3, null, null);
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r
    public final boolean zzb(Class<?> cls) {
        return cn.class.isAssignableFrom(cls);
    }
}
