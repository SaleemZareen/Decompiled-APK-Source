package jxl.write.biff;

/* JADX INFO: compiled from: ProtectRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class n1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12110d;

    public n1(boolean z) {
        super(jxl.biff.i0.J);
        this.f12109c = z;
        byte[] bArr = new byte[2];
        this.f12110d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12110d;
    }
}
