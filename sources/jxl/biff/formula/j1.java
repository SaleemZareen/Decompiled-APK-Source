package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: UnaryOperator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class j1 extends o0 {
    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArrA = l()[0].a();
        byte[] bArr = new byte[bArrA.length + 1];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        bArr[bArrA.length] = p().a();
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        r0[] r0VarArrL = l();
        stringBuffer.append(o());
        r0VarArrL[0].c(stringBuffer);
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        j((r0) stack.pop());
    }

    abstract String o();

    abstract g1 p();

    public int q(byte[] bArr, int i) {
        return 0;
    }
}
