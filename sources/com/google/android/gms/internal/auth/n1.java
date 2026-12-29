package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class n1 extends p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5313d;

    /* synthetic */ n1(byte[] bArr, int i, int i2, boolean z, m1 m1Var) {
        super(null);
        this.f5313d = Integer.MAX_VALUE;
        this.f5311b = 0;
    }

    public final int c(int i) throws zzfa {
        int i2 = this.f5313d;
        this.f5313d = 0;
        int i3 = this.f5311b + this.f5312c;
        this.f5311b = i3;
        if (i3 > 0) {
            this.f5312c = i3;
            this.f5311b = i3 - i3;
        } else {
            this.f5312c = 0;
        }
        return i2;
    }
}
