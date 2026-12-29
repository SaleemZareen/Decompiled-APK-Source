package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f5818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f5820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5821d;

    e0(t tVar, String str, Object[] objArr) {
        this.f5818a = tVar;
        this.f5819b = str;
        this.f5820c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f5821d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f5821d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    final String a() {
        return this.f5819b;
    }

    final Object[] b() {
        return this.f5820c;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public final boolean zza() {
        return (this.f5821d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public final t zzb() {
        return this.f5818a;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public final int zzc() {
        return (this.f5821d & 1) == 1 ? 1 : 2;
    }
}
