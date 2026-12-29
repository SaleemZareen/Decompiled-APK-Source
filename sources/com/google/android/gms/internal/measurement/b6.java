package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class b6 implements f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b6 f6290a = new b6();

    private b6() {
    }

    public static b6 b() {
        return f6290a;
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final e7 a(Class<?> cls) {
        if (!f6.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (e7) f6.s(cls.asSubclass(f6.class)).v(3, null, null);
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final boolean zzb(Class<?> cls) {
        return f6.class.isAssignableFrom(cls);
    }
}
