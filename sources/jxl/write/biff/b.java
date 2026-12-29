package jxl.write.biff;

/* JADX INFO: compiled from: BackupRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12011d;

    public b(boolean z) {
        super(jxl.biff.i0.c0);
        this.f12010c = z;
        byte[] bArr = new byte[2];
        this.f12011d = bArr;
        if (z) {
            jxl.biff.d0.f(1, bArr, 0);
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12011d;
    }
}
