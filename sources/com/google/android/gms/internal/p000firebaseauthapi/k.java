package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class k implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r[] f5930a;

    k(r... rVarArr) {
        this.f5930a = rVarArr;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r
    public final q a(Class<?> cls) {
        r[] rVarArr = this.f5930a;
        for (int i = 0; i < 2; i++) {
            r rVar = rVarArr[i];
            if (rVar.zzb(cls)) {
                return rVar.a(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r
    public final boolean zzb(Class<?> cls) {
        r[] rVarArr = this.f5930a;
        for (int i = 0; i < 2; i++) {
            if (rVarArr[i].zzb(cls)) {
                return true;
            }
        }
        return false;
    }
}
