package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class d2 implements k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d2 f6556a = new d2();

    private d2() {
    }

    public static d2 a() {
        return f6556a;
    }

    @Override // com.google.android.gms.internal.vision.k3
    public final boolean zza(Class<?> cls) {
        return c2.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.vision.k3
    public final h3 zzb(Class<?> cls) {
        if (!c2.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (h3) c2.k(cls.asSubclass(c2.class)).m(c2.f.f6544c, null, null);
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e2);
        }
    }
}
