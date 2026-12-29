package jxl.biff.formula;

/* JADX INFO: compiled from: MemArea.java */
/* JADX INFO: loaded from: classes2.dex */
class d0 extends e1 {
    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        r0[] r0VarArrK = k();
        if (r0VarArrK.length == 1) {
            r0VarArrK[0].c(stringBuffer);
        } else if (r0VarArrK.length == 2) {
            r0VarArrK[1].c(stringBuffer);
            stringBuffer.append(':');
            r0VarArrK[0].c(stringBuffer);
        }
    }

    @Override // jxl.biff.formula.e1
    public int l(byte[] bArr, int i) {
        m(jxl.biff.d0.c(bArr[i + 4], bArr[i + 5]));
        return 6;
    }
}
