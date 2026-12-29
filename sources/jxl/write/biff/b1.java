package jxl.write.biff;

/* JADX INFO: compiled from: NineteenFourRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class b1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12014d;

    public b1(boolean z) {
        super(jxl.biff.i0.e0);
        this.f12013c = z;
        byte[] bArr = new byte[2];
        this.f12014d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12014d;
    }
}
