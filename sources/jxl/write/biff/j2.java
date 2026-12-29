package jxl.write.biff;

/* JADX INFO: compiled from: VerticalCentreRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class j2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12079d;

    public j2(boolean z) {
        super(jxl.biff.i0.Q);
        this.f12079d = z;
        byte[] bArr = new byte[2];
        this.f12078c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12078c;
    }
}
