package jxl.write.biff;

/* JADX INFO: compiled from: GuttersRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class i0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12065f;
    private int g;

    public i0() {
        super(jxl.biff.i0.U);
    }

    public void A(int i) {
        this.g = i;
        this.f12064e = (i * 14) + 1;
    }

    public void B(int i) {
        this.f12065f = i;
        this.f12063d = (i * 14) + 1;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[8];
        this.f12062c = bArr;
        jxl.biff.d0.f(this.f12063d, bArr, 0);
        jxl.biff.d0.f(this.f12064e, this.f12062c, 2);
        jxl.biff.d0.f(this.f12065f, this.f12062c, 4);
        jxl.biff.d0.f(this.g, this.f12062c, 6);
        return this.f12062c;
    }
}
