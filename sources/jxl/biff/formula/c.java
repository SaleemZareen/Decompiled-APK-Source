package jxl.biff.formula;

/* JADX INFO: compiled from: Area.java */
/* JADX INFO: loaded from: classes2.dex */
class c extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11776f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    static {
        jxl.common.b.a(c.class);
    }

    c() {
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[9];
        bArr[0] = !i() ? g1.o.a() : g1.o.b();
        jxl.biff.d0.f(this.f11776f, bArr, 1);
        jxl.biff.d0.f(this.h, bArr, 3);
        int i = this.f11775e;
        if (this.j) {
            i |= 32768;
        }
        if (this.i) {
            i |= 16384;
        }
        jxl.biff.d0.f(i, bArr, 5);
        int i2 = this.g;
        if (this.l) {
            i2 |= 32768;
        }
        if (this.k) {
            i2 |= 16384;
        }
        jxl.biff.d0.f(i2, bArr, 7);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.c(this.f11775e, this.f11776f, stringBuffer);
        stringBuffer.append(':');
        jxl.biff.i.c(this.g, this.h, stringBuffer);
    }

    int j() {
        return this.f11775e;
    }

    int k() {
        return this.g;
    }

    public int l(byte[] bArr, int i) {
        this.f11776f = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        this.h = jxl.biff.d0.c(bArr[i + 2], bArr[i + 3]);
        int iC = jxl.biff.d0.c(bArr[i + 4], bArr[i + 5]);
        this.f11775e = iC & 255;
        this.i = (iC & 16384) != 0;
        this.j = (iC & 32768) != 0;
        int iC2 = jxl.biff.d0.c(bArr[i + 6], bArr[i + 7]);
        this.g = iC2 & 255;
        this.k = (iC2 & 16384) != 0;
        this.l = (iC2 & 32768) != 0;
        return 8;
    }

    protected void m(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f11775e = i;
        this.g = i2;
        this.f11776f = i3;
        this.h = i4;
        this.i = z;
        this.k = z2;
        this.j = z3;
        this.l = z4;
    }

    c(String str) {
        int iIndexOf = str.indexOf(":");
        jxl.common.a.a(iIndexOf != -1);
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        this.f11775e = jxl.biff.i.f(strSubstring);
        this.f11776f = jxl.biff.i.i(strSubstring);
        this.g = jxl.biff.i.f(strSubstring2);
        this.h = jxl.biff.i.i(strSubstring2);
        this.i = jxl.biff.i.j(strSubstring);
        this.j = jxl.biff.i.k(strSubstring);
        this.k = jxl.biff.i.j(strSubstring2);
        this.l = jxl.biff.i.k(strSubstring2);
    }
}
