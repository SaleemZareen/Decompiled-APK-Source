package jxl.write.biff;

/* JADX INFO: compiled from: PrecisionRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class i1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12067d;

    public i1(boolean z) {
        super(jxl.biff.i0.f0);
        this.f12066c = z;
        byte[] bArr = new byte[2];
        this.f12067d = bArr;
        if (z) {
            return;
        }
        jxl.biff.d0.f(1, bArr, 0);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12067d;
    }
}
