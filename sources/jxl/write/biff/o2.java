package jxl.write.biff;

/* JADX INFO: compiled from: WindowProtectRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class o2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12119d;

    public o2(boolean z) {
        super(jxl.biff.i0.V);
        this.f12118c = z;
        byte[] bArr = new byte[2];
        this.f12119d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12119d;
    }
}
