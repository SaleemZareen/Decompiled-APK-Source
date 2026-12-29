package jxl.write.biff;

/* JADX INFO: compiled from: DefaultRowHeightRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class u extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12149e;

    public u(int i, boolean z) {
        super(jxl.biff.i0.C);
        this.f12147c = new byte[4];
        this.f12148d = i;
        this.f12149e = z;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        if (this.f12149e) {
            byte[] bArr = this.f12147c;
            bArr[0] = (byte) (bArr[0] | 1);
        }
        jxl.biff.d0.f(this.f12148d, this.f12147c, 2);
        return this.f12147c;
    }
}
