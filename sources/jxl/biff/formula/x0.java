package jxl.biff.formula;

/* JADX INFO: compiled from: SharedFormulaArea.java */
/* JADX INFO: loaded from: classes2.dex */
class x0 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11834f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private jxl.a m;

    public x0(jxl.a aVar) {
        this.m = aVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[9];
        bArr[0] = g1.o.a();
        jxl.biff.d0.f(this.f11834f, bArr, 1);
        jxl.biff.d0.f(this.h, bArr, 3);
        jxl.biff.d0.f(this.f11833e, bArr, 5);
        jxl.biff.d0.f(this.g, bArr, 7);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.c(this.f11833e, this.f11834f, stringBuffer);
        stringBuffer.append(':');
        jxl.biff.i.c(this.g, this.h, stringBuffer);
    }

    public int j(byte[] bArr, int i) {
        this.f11834f = jxl.biff.d0.e(bArr[i], bArr[i + 1]);
        this.h = jxl.biff.d0.e(bArr[i + 2], bArr[i + 3]);
        int iC = jxl.biff.d0.c(bArr[i + 4], bArr[i + 5]);
        this.f11833e = iC & 255;
        boolean z = (iC & 16384) != 0;
        this.i = z;
        this.j = (iC & 32768) != 0;
        if (z) {
            this.f11833e = this.m.u() + this.f11833e;
        }
        if (this.j) {
            this.f11834f = this.m.s() + this.f11834f;
        }
        int iC2 = jxl.biff.d0.c(bArr[i + 6], bArr[i + 7]);
        this.g = iC2 & 255;
        boolean z2 = (iC2 & 16384) != 0;
        this.k = z2;
        this.l = (iC2 & 32768) != 0;
        if (z2) {
            this.g = this.m.u() + this.g;
        }
        if (!this.l) {
            return 8;
        }
        this.h = this.m.s() + this.h;
        return 8;
    }
}
