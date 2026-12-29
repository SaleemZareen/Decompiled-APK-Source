package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class d1 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d1 f5402a = new d1();

    private d1() {
    }

    public static d1 a() {
        return f5402a;
    }

    @Override // com.google.android.gms.internal.clearcut.h2
    public final boolean zza(Class<?> cls) {
        return e1.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.clearcut.h2
    public final g2 zzb(Class<?> cls) {
        if (!e1.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (g2) e1.r(cls.asSubclass(e1.class)).k(e1.e.f5408c, null, null);
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e2);
        }
    }
}
