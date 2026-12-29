package jxl.write.biff;

/* JADX INFO: compiled from: CalcCountRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12054c;

    public h(int i) {
        super(jxl.biff.i0.k0);
        this.f12054c = i;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[2];
        jxl.biff.d0.f(this.f12054c, bArr, 0);
        return bArr;
    }
}
