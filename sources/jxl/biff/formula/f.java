package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: BinaryOperator.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class f extends o0 {
    static {
        jxl.common.b.a(f.class);
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        r0[] r0VarArrL = l();
        byte[] bArr = new byte[0];
        int length = r0VarArrL.length - 1;
        while (length >= 0) {
            byte[] bArrA = r0VarArrL[length].a();
            byte[] bArr2 = new byte[bArr.length + bArrA.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(bArrA, 0, bArr2, bArr.length, bArrA.length);
            length--;
            bArr = bArr2;
        }
        byte[] bArr3 = new byte[bArr.length + 1];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        bArr3[bArr.length] = p().a();
        return bArr3;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        r0[] r0VarArrL = l();
        r0VarArrL[1].c(stringBuffer);
        stringBuffer.append(o());
        r0VarArrL[0].c(stringBuffer);
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        r0 r0Var = (r0) stack.pop();
        r0 r0Var2 = (r0) stack.pop();
        j(r0Var);
        j(r0Var2);
    }

    abstract String o();

    abstract g1 p();

    public int q(byte[] bArr, int i) {
        return 0;
    }
}
