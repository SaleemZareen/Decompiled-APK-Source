package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: VariableArgFunction.java */
/* JADX INFO: loaded from: classes2.dex */
class l1 extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w f11802f;
    private int g;
    private boolean h = false;
    private jxl.j i;

    static {
        jxl.common.b.a(l1.class);
    }

    public l1(jxl.j jVar) {
        this.i = jVar;
    }

    private void p() {
        if (this.f11802f == w.g) {
            r0[] r0VarArrL = l();
            for (int length = r0VarArrL.length - 1; length >= 0; length--) {
                if (r0VarArrL[length] instanceof c) {
                    r0VarArrL[length].e();
                }
            }
        }
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        p();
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
        byte[] bArr3 = new byte[bArr.length + 4];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        bArr3[bArr.length] = !i() ? g1.K.a() : g1.K.b();
        bArr3[bArr.length + 1] = (byte) this.g;
        jxl.biff.d0.f(this.f11802f.a(), bArr3, bArr.length + 2);
        return bArr3;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(this.f11802f.e(this.i));
        stringBuffer.append('(');
        if (this.g > 0) {
            r0[] r0VarArrL = l();
            if (this.h) {
                r0VarArrL[0].c(stringBuffer);
                for (int i = 1; i < this.g; i++) {
                    stringBuffer.append(',');
                    r0VarArrL[i].c(stringBuffer);
                }
            } else {
                r0VarArrL[this.g - 1].c(stringBuffer);
                for (int i2 = this.g - 2; i2 >= 0; i2--) {
                    stringBuffer.append(',');
                    r0VarArrL[i2].c(stringBuffer);
                }
            }
        }
        stringBuffer.append(')');
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        int i = this.g;
        r0[] r0VarArr = new r0[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            r0VarArr[i2] = (r0) stack.pop();
        }
        for (int i3 = 0; i3 < this.g; i3++) {
            j(r0VarArr[i3]);
        }
    }

    @Override // jxl.biff.formula.o0
    int m() {
        return 3;
    }

    w o() {
        return this.f11802f;
    }

    public int q(byte[] bArr, int i) throws FormulaException {
        this.g = bArr[i];
        int iC = jxl.biff.d0.c(bArr[i + 1], bArr[i + 2]);
        w wVarB = w.b(iC);
        this.f11802f = wVarB;
        if (wVarB != w.i) {
            return 3;
        }
        throw new FormulaException(FormulaException.g, iC);
    }

    public l1(w wVar, int i, jxl.j jVar) {
        this.f11802f = wVar;
        this.g = i;
        this.i = jVar;
    }
}
