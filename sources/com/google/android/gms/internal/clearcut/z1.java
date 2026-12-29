package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class z1 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h2[] f5548a;

    z1(h2... h2VarArr) {
        this.f5548a = h2VarArr;
    }

    @Override // com.google.android.gms.internal.clearcut.h2
    public final boolean zza(Class<?> cls) {
        for (h2 h2Var : this.f5548a) {
            if (h2Var.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.clearcut.h2
    public final g2 zzb(Class<?> cls) {
        for (h2 h2Var : this.f5548a) {
            if (h2Var.zza(cls)) {
                return h2Var.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
