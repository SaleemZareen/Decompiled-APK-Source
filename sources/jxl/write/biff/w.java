package jxl.write.biff;

/* JADX INFO: compiled from: DimensionRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class w extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f12165e;

    public w(int i, int i2) {
        super(jxl.biff.i0.h);
        this.f12163c = i;
        this.f12164d = i2;
        byte[] bArr = new byte[14];
        this.f12165e = bArr;
        jxl.biff.d0.a(i, bArr, 4);
        jxl.biff.d0.f(this.f12164d, this.f12165e, 10);
    }

    @Override // jxl.biff.l0
    protected byte[] y() {
        return this.f12165e;
    }
}
