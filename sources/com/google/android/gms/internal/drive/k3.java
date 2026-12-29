package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class k3 extends i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5620e;

    private k3(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f5620e = Integer.MAX_VALUE;
        this.f5616a = i2 + i;
        this.f5618c = i;
        this.f5619d = i;
    }

    @Override // com.google.android.gms.internal.drive.i3
    public final int b() {
        return this.f5618c - this.f5619d;
    }

    @Override // com.google.android.gms.internal.drive.i3
    public final int c(int i) throws zzkq {
        if (i < 0) {
            throw zzkq.b();
        }
        int iB = i + b();
        int i2 = this.f5620e;
        if (iB > i2) {
            throw zzkq.a();
        }
        this.f5620e = iB;
        int i3 = this.f5616a + this.f5617b;
        this.f5616a = i3;
        int i4 = i3 - this.f5619d;
        if (i4 > iB) {
            int i5 = i4 - iB;
            this.f5617b = i5;
            this.f5616a = i3 - i5;
        } else {
            this.f5617b = 0;
        }
        return i2;
    }
}
