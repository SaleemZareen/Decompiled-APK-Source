package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class l3 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a3 f5301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5302b = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f5303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5304d;

    l3(a3 a3Var, String str, Object[] objArr) {
        this.f5301a = a3Var;
        this.f5303c = objArr;
        char cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (cCharAt < 55296) {
            this.f5304d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i3);
            if (cCharAt2 < 55296) {
                this.f5304d = (cCharAt2 << i2) | i;
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    final String a() {
        return this.f5302b;
    }

    final Object[] b() {
        return this.f5303c;
    }

    @Override // com.google.android.gms.internal.auth.x2
    public final a3 zza() {
        return this.f5301a;
    }

    @Override // com.google.android.gms.internal.auth.x2
    public final boolean zzb() {
        return (this.f5304d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.auth.x2
    public final int zzc() {
        return (this.f5304d & 1) == 1 ? 1 : 2;
    }
}
