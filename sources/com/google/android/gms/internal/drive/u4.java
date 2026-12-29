package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class u4 implements c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c5[] f5675a;

    u4(c5... c5VarArr) {
        this.f5675a = c5VarArr;
    }

    @Override // com.google.android.gms.internal.drive.c5
    public final b5 a(Class<?> cls) {
        for (c5 c5Var : this.f5675a) {
            if (c5Var.zzb(cls)) {
                return c5Var.a(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.internal.drive.c5
    public final boolean zzb(Class<?> cls) {
        for (c5 c5Var : this.f5675a) {
            if (c5Var.zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
