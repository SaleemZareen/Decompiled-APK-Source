package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class y1 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y1 f5369a = new y1();

    private y1() {
    }

    public static y1 b() {
        return f5369a;
    }

    @Override // com.google.android.gms.internal.auth.y2
    public final boolean a(Class cls) {
        return b2.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.auth.y2
    public final x2 zzb(Class cls) {
        if (!b2.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (x2) b2.a(cls.asSubclass(b2.class)).g(3, null, null);
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e2);
        }
    }
}
