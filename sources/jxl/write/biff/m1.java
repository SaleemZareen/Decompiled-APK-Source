package jxl.write.biff;

/* JADX INFO: compiled from: Prot4RevRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class m1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12095d;

    public m1(boolean z) {
        super(jxl.biff.i0.W);
        this.f12094c = z;
        byte[] bArr = new byte[2];
        this.f12095d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12095d;
    }
}
