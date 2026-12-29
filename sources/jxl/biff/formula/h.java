package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: BuiltInFunction.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w f11789f;
    private jxl.j g;

    static {
        jxl.common.b.a(h.class);
    }

    public h(jxl.j jVar) {
        this.g = jVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        r0[] r0VarArrL = l();
        byte[] bArr = new byte[0];
        int i = 0;
        while (i < r0VarArrL.length) {
            byte[] bArrA = r0VarArrL[i].a();
            byte[] bArr2 = new byte[bArr.length + bArrA.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(bArrA, 0, bArr2, bArr.length, bArrA.length);
            i++;
            bArr = bArr2;
        }
        byte[] bArr3 = new byte[bArr.length + 3];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        bArr3[bArr.length] = !i() ? g1.J.a() : g1.J.b();
        jxl.biff.d0.f(this.f11789f.a(), bArr3, bArr.length + 1);
        return bArr3;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(this.f11789f.e(this.g));
        stringBuffer.append('(');
        int iF = this.f11789f.f();
        if (iF > 0) {
            r0[] r0VarArrL = l();
            r0VarArrL[0].c(stringBuffer);
            for (int i = 1; i < iF; i++) {
                stringBuffer.append(',');
                r0VarArrL[i].c(stringBuffer);
            }
        }
        stringBuffer.append(')');
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        r0[] r0VarArr = new r0[this.f11789f.f()];
        for (int iF = this.f11789f.f() - 1; iF >= 0; iF--) {
            r0VarArr[iF] = (r0) stack.pop();
        }
        for (int i = 0; i < this.f11789f.f(); i++) {
            j(r0VarArr[i]);
        }
    }

    @Override // jxl.biff.formula.o0
    int m() {
        return 3;
    }

    public int o(byte[] bArr, int i) {
        int iC = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        w wVarB = w.b(iC);
        this.f11789f = wVarB;
        jxl.common.a.b(wVarB != w.i, "function code " + iC);
        return 2;
    }

    public h(w wVar, jxl.j jVar) {
        this.f11789f = wVar;
        this.g = jVar;
    }
}
