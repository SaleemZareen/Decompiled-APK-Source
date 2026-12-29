package jxl.biff.formula;

/* JADX INFO: compiled from: RangeSeparator.java */
/* JADX INFO: loaded from: classes2.dex */
class w0 extends f {
    @Override // jxl.biff.formula.f, jxl.biff.formula.r0
    byte[] a() {
        h();
        n();
        byte[] bArrA = super.a();
        byte[] bArr = new byte[bArrA.length + 3];
        System.arraycopy(bArrA, 0, bArr, 3, bArrA.length);
        bArr[0] = g1.M.a();
        jxl.biff.d0.f(bArrA.length, bArr, 1);
        return bArr;
    }

    @Override // jxl.biff.formula.o0
    int m() {
        return 1;
    }

    @Override // jxl.biff.formula.f
    public String o() {
        return ":";
    }

    @Override // jxl.biff.formula.f
    g1 p() {
        return g1.I;
    }
}
