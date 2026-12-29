package jxl.biff.formula;

/* JADX INFO: compiled from: ErrorConstant.java */
/* JADX INFO: loaded from: classes2.dex */
class s extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f11818e;

    public s() {
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        return new byte[]{g1.g.a(), (byte) this.f11818e.a()};
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append(this.f11818e.b());
    }

    public int j(byte[] bArr, int i) {
        this.f11818e = u.c(bArr[i]);
        return 1;
    }

    public s(String str) {
        this.f11818e = u.d(str);
    }
}
