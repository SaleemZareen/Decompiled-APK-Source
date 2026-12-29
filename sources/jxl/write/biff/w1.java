package jxl.write.biff;

/* JADX INFO: compiled from: ScenarioProtectRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class w1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12170d;

    public w1(boolean z) {
        super(jxl.biff.i0.K);
        this.f12169c = z;
        byte[] bArr = new byte[2];
        this.f12170d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12170d;
    }
}
