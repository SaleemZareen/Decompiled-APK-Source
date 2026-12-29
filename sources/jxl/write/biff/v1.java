package jxl.write.biff;

/* JADX INFO: compiled from: SaveRecalcRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class v1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12162d;

    public v1(boolean z) {
        super(jxl.biff.i0.z);
        this.f12162d = z;
        byte[] bArr = new byte[2];
        this.f12161c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12161c;
    }
}
