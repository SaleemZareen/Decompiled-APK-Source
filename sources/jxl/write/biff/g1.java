package jxl.write.biff;

/* JADX INFO: compiled from: PaneRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class g1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12053d;

    public g1(int i, int i2) {
        super(jxl.biff.i0.F0);
        this.f12052c = i2;
        this.f12053d = i;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[10];
        int i = 0;
        jxl.biff.d0.f(this.f12053d, bArr, 0);
        jxl.biff.d0.f(this.f12052c, bArr, 2);
        int i2 = this.f12052c;
        if (i2 > 0) {
            jxl.biff.d0.f(i2, bArr, 4);
        }
        int i3 = this.f12053d;
        if (i3 > 0) {
            jxl.biff.d0.f(i3, bArr, 6);
        }
        int i4 = this.f12052c;
        if (i4 > 0 && this.f12053d == 0) {
            i = 2;
        } else if (i4 == 0 && this.f12053d > 0) {
            i = 1;
        } else if (i4 <= 0 || this.f12053d <= 0) {
            i = 3;
        }
        jxl.biff.d0.f(i, bArr, 8);
        return bArr;
    }
}
