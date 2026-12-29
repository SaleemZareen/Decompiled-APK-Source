package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class r2 implements y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2[] f5337a;

    r2(y2... y2VarArr) {
        this.f5337a = y2VarArr;
    }

    @Override // com.google.android.gms.internal.auth.y2
    public final boolean a(Class cls) {
        y2[] y2VarArr = this.f5337a;
        for (int i = 0; i < 2; i++) {
            if (y2VarArr[i].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.auth.y2
    public final x2 zzb(Class cls) {
        y2[] y2VarArr = this.f5337a;
        for (int i = 0; i < 2; i++) {
            y2 y2Var = y2VarArr[i];
            if (y2Var.a(cls)) {
                return y2Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }
}
