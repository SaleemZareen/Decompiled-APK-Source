package com.google.zxing.f.b;

/* JADX INFO: compiled from: SimpleToken.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f9905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f9906d;

    e(g gVar, int i, int i2) {
        super(gVar);
        this.f9905c = (short) i;
        this.f9906d = (short) i2;
    }

    @Override // com.google.zxing.f.b.g
    void c(com.google.zxing.g.a aVar, byte[] bArr) {
        aVar.d(this.f9905c, this.f9906d);
    }

    public String toString() {
        short s = this.f9905c;
        short s2 = this.f9906d;
        return "<" + Integer.toBinaryString((s & ((1 << s2) - 1)) | (1 << s2) | (1 << this.f9906d)).substring(1) + '>';
    }
}
