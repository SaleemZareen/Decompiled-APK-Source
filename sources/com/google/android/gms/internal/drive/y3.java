package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class y3 implements c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y3 f5697a = new y3();

    private y3() {
    }

    public static y3 b() {
        return f5697a;
    }

    @Override // com.google.android.gms.internal.drive.c5
    public final b5 a(Class<?> cls) {
        if (!z3.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (b5) z3.q(cls.asSubclass(z3.class)).j(z3.d.f5704c, null, null);
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e2);
        }
    }

    @Override // com.google.android.gms.internal.drive.c5
    public final boolean zzb(Class<?> cls) {
        return z3.class.isAssignableFrom(cls);
    }
}
