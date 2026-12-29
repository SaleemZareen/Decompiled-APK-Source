package jxl.write.biff;

/* JADX INFO: compiled from: PrintGridLinesRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class j1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12077d;

    public j1(boolean z) {
        super(jxl.biff.i0.S);
        this.f12077d = z;
        byte[] bArr = new byte[2];
        this.f12076c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12076c;
    }
}
