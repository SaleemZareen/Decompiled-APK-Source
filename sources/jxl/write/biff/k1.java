package jxl.write.biff;

/* JADX INFO: compiled from: PrintHeadersRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class k1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12083d;

    public k1(boolean z) {
        super(jxl.biff.i0.M);
        this.f12083d = z;
        byte[] bArr = new byte[2];
        this.f12082c = bArr;
        if (z) {
            bArr[0] = 1;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12082c;
    }
}
