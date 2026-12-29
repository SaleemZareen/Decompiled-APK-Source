package jxl.biff.formula;

import jxl.biff.NameRangeException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: NameRange.java */
/* JADX INFO: loaded from: classes2.dex */
class j0 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.biff.j0 f11800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f11801f;
    private int g;

    static {
        jxl.common.b.a(j0.class);
    }

    public j0(jxl.biff.j0 j0Var) {
        this.f11800e = j0Var;
        jxl.common.a.a(j0Var != null);
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[5];
        g1 g1Var = g1.p;
        bArr[0] = g1Var.e();
        if (b() == q0.f11813b) {
            bArr[0] = g1Var.c();
        }
        jxl.biff.d0.f(this.g, bArr, 1);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(this.f11801f);
    }

    public int j(byte[] bArr, int i) throws FormulaException {
        try {
            int iC = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
            this.g = iC;
            this.f11801f = this.f11800e.a(iC - 1);
            return 4;
        } catch (NameRangeException unused) {
            throw new FormulaException(FormulaException.l, BuildConfig.FLAVOR);
        }
    }

    public j0(String str, jxl.biff.j0 j0Var) throws FormulaException {
        this.f11801f = str;
        this.f11800e = j0Var;
        int iB = j0Var.b(str);
        this.g = iB;
        if (iB >= 0) {
            this.g = iB + 1;
            return;
        }
        throw new FormulaException(FormulaException.l, this.f11801f);
    }
}
