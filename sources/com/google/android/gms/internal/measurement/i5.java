package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class i5 extends j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6349c;

    /* synthetic */ i5(byte[] bArr, int i, int i2, boolean z, h5 h5Var) {
        super(null);
        this.f6349c = Integer.MAX_VALUE;
        this.f6347a = 0;
    }

    public final int c(int i) throws zzic {
        int i2 = this.f6349c;
        this.f6349c = 0;
        int i3 = this.f6347a + this.f6348b;
        this.f6347a = i3;
        if (i3 > 0) {
            this.f6348b = i3;
            this.f6347a = 0;
        } else {
            this.f6348b = 0;
        }
        return i2;
    }
}
