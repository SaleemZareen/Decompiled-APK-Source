package jxl.biff.formula;

/* JADX INFO: compiled from: SubExpression.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e1 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r0[] f11781f;

    protected e1() {
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        return null;
    }

    public int j() {
        return this.f11780e;
    }

    protected r0[] k() {
        return this.f11781f;
    }

    public int l(byte[] bArr, int i) {
        this.f11780e = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        return 2;
    }

    protected final void m(int i) {
        this.f11780e = i;
    }

    public void n(r0[] r0VarArr) {
        this.f11781f = r0VarArr;
    }
}
