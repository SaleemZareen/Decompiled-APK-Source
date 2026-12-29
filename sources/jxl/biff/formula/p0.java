package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: Parenthesis.java */
/* JADX INFO: loaded from: classes2.dex */
class p0 extends o0 {
    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArrA = l()[0].a();
        byte[] bArr = new byte[bArrA.length + 1];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        bArr[bArrA.length] = o().a();
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        r0[] r0VarArrL = l();
        stringBuffer.append('(');
        r0VarArrL[0].c(stringBuffer);
        stringBuffer.append(')');
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        j((r0) stack.pop());
    }

    @Override // jxl.biff.formula.o0
    int m() {
        return 4;
    }

    g1 o() {
        return g1.v;
    }

    public int p(byte[] bArr, int i) {
        return 0;
    }
}
