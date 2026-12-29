package jxl.write.biff;

/* JADX INFO: compiled from: IndexRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class o0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12117f;
    private int g;

    public o0(int i, int i2, int i3) {
        super(jxl.biff.i0.n);
        this.f12116e = i;
        this.f12115d = i2;
        this.f12117f = i3;
        this.f12114c = new byte[(i3 * 4) + 16];
        this.g = 16;
    }

    void A(int i) {
        jxl.biff.d0.a(i - this.f12116e, this.f12114c, this.g);
        this.g += 4;
    }

    void B(int i) {
        jxl.biff.d0.a(i - this.f12116e, this.f12114c, 12);
    }

    @Override // jxl.biff.l0
    protected byte[] y() {
        jxl.biff.d0.a(this.f12115d, this.f12114c, 8);
        return this.f12114c;
    }
}
