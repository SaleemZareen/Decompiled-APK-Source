package jxl.write.biff;

/* JADX INFO: compiled from: ObjectProtectRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class e1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12038d;

    public e1(boolean z) {
        super(jxl.biff.i0.L);
        this.f12037c = z;
        byte[] bArr = new byte[2];
        this.f12038d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12038d;
    }
}
