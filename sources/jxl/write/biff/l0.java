package jxl.write.biff;

/* JADX INFO: compiled from: HorizontalCentreRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class l0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12087d;

    public l0(boolean z) {
        super(jxl.biff.i0.P);
        this.f12087d = z;
        byte[] bArr = new byte[2];
        this.f12086c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12086c;
    }
}
