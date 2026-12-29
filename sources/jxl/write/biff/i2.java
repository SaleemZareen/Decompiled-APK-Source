package jxl.write.biff;

/* JADX INFO: compiled from: UsesElfsRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class i2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12069d;

    public i2() {
        super(jxl.biff.i0.s0);
        this.f12069d = true;
        this.f12068c = new byte[]{1, 0};
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12068c;
    }
}
