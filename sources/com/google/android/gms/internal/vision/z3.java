package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class z3 implements h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j3 f6674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f6676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6677d;

    z3(j3 j3Var, String str, Object[] objArr) {
        this.f6674a = j3Var;
        this.f6675b = str;
        this.f6676c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f6677d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f6677d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    final String a() {
        return this.f6675b;
    }

    final Object[] b() {
        return this.f6676c;
    }

    @Override // com.google.android.gms.internal.vision.h3
    public final int zza() {
        return (this.f6677d & 1) == 1 ? y3.f6668a : y3.f6669b;
    }

    @Override // com.google.android.gms.internal.vision.h3
    public final boolean zzb() {
        return (this.f6677d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.vision.h3
    public final j3 zzc() {
        return this.f6674a;
    }
}
