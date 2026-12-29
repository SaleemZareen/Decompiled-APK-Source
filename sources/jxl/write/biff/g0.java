package jxl.write.biff;

/* JADX INFO: compiled from: FunctionGroupCountRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class g0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12051d;

    public g0() {
        super(jxl.biff.i0.H);
        this.f12051d = 14;
        byte[] bArr = new byte[2];
        this.f12050c = bArr;
        jxl.biff.d0.f(14, bArr, 0);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12050c;
    }
}
