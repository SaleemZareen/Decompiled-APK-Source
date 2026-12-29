package jxl.write.biff;

/* JADX INFO: compiled from: IterationRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class r0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12128d;

    public r0(boolean z) {
        super(jxl.biff.i0.q0);
        this.f12127c = z;
        byte[] bArr = new byte[2];
        this.f12128d = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12128d;
    }
}
