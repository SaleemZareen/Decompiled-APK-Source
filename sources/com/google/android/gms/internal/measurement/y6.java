package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class y6 implements f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f7[] f6512a;

    y6(f7... f7VarArr) {
        this.f6512a = f7VarArr;
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final e7 a(Class<?> cls) {
        f7[] f7VarArr = this.f6512a;
        for (int i = 0; i < 2; i++) {
            f7 f7Var = f7VarArr[i];
            if (f7Var.zzb(cls)) {
                return f7Var.a(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final boolean zzb(Class<?> cls) {
        f7[] f7VarArr = this.f6512a;
        for (int i = 0; i < 2; i++) {
            if (f7VarArr[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
