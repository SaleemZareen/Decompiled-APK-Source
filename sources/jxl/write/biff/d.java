package jxl.write.biff;

/* JADX INFO: compiled from: BookboolRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12021d;

    public d(boolean z) {
        super(jxl.biff.i0.g0);
        this.f12020c = z;
        byte[] bArr = new byte[2];
        this.f12021d = bArr;
        if (z) {
            return;
        }
        jxl.biff.d0.f(1, bArr, 0);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12021d;
    }
}
