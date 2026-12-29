package jxl.write.biff;

/* JADX INFO: compiled from: Window1Record.java */
/* JADX INFO: loaded from: classes2.dex */
class m2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12097d;

    public m2(int i) {
        super(jxl.biff.i0.a0);
        this.f12097d = i;
        byte[] bArr = {104, 1, 14, 1, 92, 58, -66, 35, 56, 0, 0, 0, 0, 0, 1, 0, 88, 2};
        this.f12096c = bArr;
        jxl.biff.d0.f(i, bArr, 10);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12096c;
    }
}
