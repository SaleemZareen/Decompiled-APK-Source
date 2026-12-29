package jxl.write.biff;

/* JADX INFO: compiled from: GridSetRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class h0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12056d;

    public h0(boolean z) {
        super(jxl.biff.i0.T);
        this.f12056d = z;
        byte[] bArr = new byte[2];
        this.f12055c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12055c;
    }
}
