package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class k1 extends j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6586e;

    private k1(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f6586e = Integer.MAX_VALUE;
        this.f6582a = i2 + i;
        this.f6584c = i;
        this.f6585d = i;
    }

    private final void f() {
        int i = this.f6582a + this.f6583b;
        this.f6582a = i;
        int i2 = i - this.f6585d;
        int i3 = this.f6586e;
        if (i2 <= i3) {
            this.f6583b = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f6583b = i4;
        this.f6582a = i - i4;
    }

    @Override // com.google.android.gms.internal.vision.j1
    public final int c(int i) throws zzjk {
        if (i < 0) {
            throw zzjk.b();
        }
        int iE = i + e();
        int i2 = this.f6586e;
        if (iE > i2) {
            throw zzjk.a();
        }
        this.f6586e = iE;
        f();
        return i2;
    }

    @Override // com.google.android.gms.internal.vision.j1
    public final int e() {
        return this.f6584c - this.f6585d;
    }
}
