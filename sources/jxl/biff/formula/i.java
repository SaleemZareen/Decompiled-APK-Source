package jxl.biff.formula;

/* JADX INFO: compiled from: CellReference3d.java */
/* JADX INFO: loaded from: classes2.dex */
class i extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11797f;
    private int g;
    private int h;
    private jxl.a i;
    private int j;
    private t k;

    static {
        jxl.common.b.a(i.class);
    }

    public i(jxl.a aVar, t tVar) {
        this.i = aVar;
        this.k = tVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[7];
        bArr[0] = g1.f11785d.a();
        jxl.biff.d0.f(this.j, bArr, 1);
        jxl.biff.d0.f(this.h, bArr, 3);
        int i = this.g;
        if (this.f11797f) {
            i |= 32768;
        }
        if (this.f11796e) {
            i |= 16384;
        }
        jxl.biff.d0.f(i, bArr, 5);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.d(this.j, this.g, !this.f11796e, this.h, !this.f11797f, this.k, stringBuffer);
    }

    public int j(byte[] bArr, int i) {
        this.j = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        this.h = jxl.biff.d0.c(bArr[i + 2], bArr[i + 3]);
        int iC = jxl.biff.d0.c(bArr[i + 4], bArr[i + 5]);
        this.g = iC & 255;
        this.f11796e = (iC & 16384) != 0;
        this.f11797f = (iC & 32768) != 0;
        return 6;
    }

    public i(String str, t tVar) throws FormulaException {
        this.k = tVar;
        this.f11796e = true;
        this.f11797f = true;
        int iIndexOf = str.indexOf(33);
        String strSubstring = str.substring(iIndexOf + 1);
        this.g = jxl.biff.i.f(strSubstring);
        this.h = jxl.biff.i.i(strSubstring);
        String strSubstring2 = str.substring(0, iIndexOf);
        if (strSubstring2.charAt(0) == '\'' && strSubstring2.charAt(strSubstring2.length() - 1) == '\'') {
            strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
        }
        int iE = tVar.e(strSubstring2);
        this.j = iE;
        if (iE < 0) {
            throw new FormulaException(FormulaException.k, strSubstring2);
        }
    }
}
