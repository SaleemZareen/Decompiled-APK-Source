package jxl.biff.formula;

import java.util.Stack;

/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes2.dex */
class e extends o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11779f;
    private int g;
    private jxl.j h;
    private l1 i;

    static {
        jxl.common.b.a(e.class);
    }

    public e(jxl.j jVar) {
        this.h = jVar;
    }

    private byte[] o() {
        r0[] r0VarArrL = this.i.l();
        int length = r0VarArrL.length;
        byte[] bArrA = r0VarArrL[0].a();
        int length2 = bArrA.length;
        int length3 = bArrA.length + 4;
        byte[] bArr = new byte[length3];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        g1 g1Var = g1.L;
        bArr[length2] = g1Var.a();
        bArr[length2 + 1] = 2;
        int i = length2 + 2;
        byte[] bArrA2 = r0VarArrL[1].a();
        int length4 = bArrA2.length + length3;
        byte[] bArr2 = new byte[length4];
        System.arraycopy(bArr, 0, bArr2, 0, length3);
        System.arraycopy(bArrA2, 0, bArr2, length3, bArrA2.length);
        int i2 = length4 + 4;
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, length4);
        bArr3[length4] = g1Var.a();
        bArr3[length4 + 1] = 8;
        int i3 = length4 + 2;
        if (length > 2) {
            jxl.biff.d0.f((i2 - i) - 2, bArr3, i);
            byte[] bArrA3 = r0VarArrL[length - 1].a();
            int length5 = bArrA3.length + i2;
            byte[] bArr4 = new byte[length5];
            System.arraycopy(bArr3, 0, bArr4, 0, i2);
            System.arraycopy(bArrA3, 0, bArr4, i2, bArrA3.length);
            bArr3 = new byte[length5 + 4];
            System.arraycopy(bArr4, 0, bArr3, 0, length5);
            bArr3[length5] = g1Var.a();
            bArr3[length5 + 1] = 8;
            bArr3[length5 + 2] = 3;
        }
        int length6 = bArr3.length;
        int length7 = bArr3.length + 4;
        byte[] bArr5 = new byte[length7];
        System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
        bArr5[length6] = g1.K.a();
        bArr5[length6 + 1] = (byte) length;
        bArr5[length6 + 2] = 1;
        bArr5[length6 + 3] = 0;
        int i4 = length7 - 1;
        if (length < 3) {
            jxl.biff.d0.f((i4 - i) - 5, bArr5, i);
        }
        jxl.biff.d0.f((i4 - i3) - 2, bArr5, i3);
        return bArr5;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[0];
        if (!r()) {
            return q() ? o() : bArr;
        }
        r0[] r0VarArrL = l();
        int length = r0VarArrL.length - 1;
        while (length >= 0) {
            byte[] bArrA = r0VarArrL[length].a();
            byte[] bArr2 = new byte[bArr.length + bArrA.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(bArrA, 0, bArr2, bArr.length, bArrA.length);
            length--;
            bArr = bArr2;
        }
        byte[] bArr3 = new byte[bArr.length + 4];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        bArr3[bArr.length] = g1.L.a();
        bArr3[bArr.length + 1] = 16;
        return bArr3;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        int i = this.f11779f;
        if ((i & 16) != 0) {
            r0[] r0VarArrL = l();
            stringBuffer.append(w.f11827f.e(this.h));
            stringBuffer.append('(');
            r0VarArrL[0].c(stringBuffer);
            stringBuffer.append(')');
            return;
        }
        if ((i & 2) != 0) {
            stringBuffer.append(w.h.e(this.h));
            stringBuffer.append('(');
            r0[] r0VarArrL2 = this.i.l();
            for (int i2 = 0; i2 < r0VarArrL2.length - 1; i2++) {
                r0VarArrL2[i2].c(stringBuffer);
                stringBuffer.append(',');
            }
            r0VarArrL2[r0VarArrL2.length - 1].c(stringBuffer);
            stringBuffer.append(')');
        }
    }

    @Override // jxl.biff.formula.o0
    public void k(Stack stack) {
        int i = this.f11779f;
        if ((i & 16) != 0) {
            j((r0) stack.pop());
        } else if ((i & 2) != 0) {
            j((r0) stack.pop());
        }
    }

    @Override // jxl.biff.formula.o0
    int m() {
        return 3;
    }

    public boolean p() {
        return (this.f11779f & 4) != 0;
    }

    public boolean q() {
        return (this.f11779f & 2) != 0;
    }

    public boolean r() {
        return (this.f11779f & 16) != 0;
    }

    public int s(byte[] bArr, int i) {
        this.f11779f = bArr[i];
        this.g = jxl.biff.d0.c(bArr[i + 1], bArr[i + 2]);
        if (p()) {
            return ((this.g + 1) * 2) + 3;
        }
        return 3;
    }

    void t(l1 l1Var) {
        this.i = l1Var;
        this.f11779f |= 2;
    }

    public e(a1 a1Var, jxl.j jVar) {
        this.h = jVar;
        if (a1Var.j(jVar) == w.f11827f) {
            this.f11779f |= 16;
        } else if (a1Var.j(this.h) == w.h) {
            this.f11779f |= 2;
        }
    }
}
