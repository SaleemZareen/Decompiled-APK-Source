package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class l0 extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5441e;

    private l0(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f5441e = Integer.MAX_VALUE;
        this.f5437a = i2 + i;
        this.f5439c = i;
        this.f5440d = i;
    }

    @Override // com.google.android.gms.internal.clearcut.j0
    public final int c() {
        return this.f5439c - this.f5440d;
    }

    @Override // com.google.android.gms.internal.clearcut.j0
    public final int d(int i) throws zzco {
        if (i < 0) {
            throw new zzco("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iC = i + c();
        int i2 = this.f5441e;
        if (iC > i2) {
            throw zzco.a();
        }
        this.f5441e = iC;
        int i3 = this.f5437a + this.f5438b;
        this.f5437a = i3;
        int i4 = i3 - this.f5440d;
        if (i4 > iC) {
            int i5 = i4 - iC;
            this.f5438b = i5;
            this.f5437a = i3 - i5;
        } else {
            this.f5438b = 0;
        }
        return i2;
    }
}
