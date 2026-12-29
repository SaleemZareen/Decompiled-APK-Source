package jxl.biff;

/* JADX INFO: compiled from: BuiltInStyle.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11764d;

    public f(int i, int i2) {
        super(i0.r0);
        this.f11763c = i;
        this.f11764d = i2;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[4];
        d0.f(this.f11763c, bArr, 0);
        bArr[1] = (byte) (bArr[1] | 128);
        bArr[2] = (byte) this.f11764d;
        bArr[3] = -1;
        return bArr;
    }
}
