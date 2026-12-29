package jxl.biff.formula;

/* JADX INFO: compiled from: BooleanValue.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11782e;

    public g() {
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[2];
        bArr[0] = g1.h.a();
        bArr[1] = (byte) (this.f11782e ? 1 : 0);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(new Boolean(this.f11782e).toString());
    }

    public int j(byte[] bArr, int i) {
        this.f11782e = bArr[i] == 1;
        return 1;
    }

    public g(String str) {
        this.f11782e = Boolean.valueOf(str).booleanValue();
    }
}
