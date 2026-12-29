package jxl.biff.formula;

/* JADX INFO: compiled from: Area3d.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11774f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private t n;

    static {
        jxl.common.b.a(b.class);
    }

    b(t tVar) {
        this.n = tVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[11];
        bArr[0] = g1.r.a();
        jxl.biff.d0.f(this.f11773e, bArr, 1);
        jxl.biff.d0.f(this.g, bArr, 3);
        jxl.biff.d0.f(this.i, bArr, 5);
        int i = this.f11774f;
        if (this.k) {
            i |= 32768;
        }
        if (this.j) {
            i |= 16384;
        }
        jxl.biff.d0.f(i, bArr, 7);
        int i2 = this.h;
        if (this.m) {
            i2 |= 32768;
        }
        if (this.l) {
            i2 |= 16384;
        }
        jxl.biff.d0.f(i2, bArr, 9);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.b(this.f11773e, this.f11774f, this.g, this.n, stringBuffer);
        stringBuffer.append(':');
        jxl.biff.i.c(this.h, this.i, stringBuffer);
    }

    int j() {
        return this.f11774f;
    }

    int k() {
        return this.h;
    }

    public int l(byte[] bArr, int i) {
        this.f11773e = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        this.g = jxl.biff.d0.c(bArr[i + 2], bArr[i + 3]);
        this.i = jxl.biff.d0.c(bArr[i + 4], bArr[i + 5]);
        int iC = jxl.biff.d0.c(bArr[i + 6], bArr[i + 7]);
        this.f11774f = iC & 255;
        this.j = (iC & 16384) != 0;
        this.k = (iC & 32768) != 0;
        int iC2 = jxl.biff.d0.c(bArr[i + 8], bArr[i + 9]);
        this.h = iC2 & 255;
        this.l = (iC2 & 16384) != 0;
        this.m = (iC2 & 32768) != 0;
        return 10;
    }

    protected void m(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f11773e = i;
        this.f11774f = i2;
        this.h = i3;
        this.g = i4;
        this.i = i5;
        this.j = z;
        this.l = z2;
        this.k = z3;
        this.m = z4;
    }

    b(String str, t tVar) throws FormulaException {
        this.n = tVar;
        int iLastIndexOf = str.lastIndexOf(":");
        jxl.common.a.a(iLastIndexOf != -1);
        String strSubstring = str.substring(iLastIndexOf + 1);
        int iIndexOf = str.indexOf(33);
        String strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
        this.f11774f = jxl.biff.i.f(strSubstring2);
        this.g = jxl.biff.i.i(strSubstring2);
        String strSubstring3 = str.substring(0, iIndexOf);
        if (strSubstring3.charAt(0) == '\'' && strSubstring3.charAt(strSubstring3.length() - 1) == '\'') {
            strSubstring3 = strSubstring3.substring(1, strSubstring3.length() - 1);
        }
        int iE = tVar.e(strSubstring3);
        this.f11773e = iE;
        if (iE >= 0) {
            this.h = jxl.biff.i.f(strSubstring);
            this.i = jxl.biff.i.i(strSubstring);
            this.j = true;
            this.k = true;
            this.l = true;
            this.m = true;
            return;
        }
        throw new FormulaException(FormulaException.k, strSubstring3);
    }
}
