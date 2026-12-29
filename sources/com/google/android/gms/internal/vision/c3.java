package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class c3 implements k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k3[] f6548a;

    c3(k3... k3VarArr) {
        this.f6548a = k3VarArr;
    }

    @Override // com.google.android.gms.internal.vision.k3
    public final boolean zza(Class<?> cls) {
        for (k3 k3Var : this.f6548a) {
            if (k3Var.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.k3
    public final h3 zzb(Class<?> cls) {
        for (k3 k3Var : this.f6548a) {
            if (k3Var.zza(cls)) {
                return k3Var.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
