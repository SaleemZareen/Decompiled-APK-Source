package jxl.write.biff;

/* JADX INFO: compiled from: HideobjRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class k0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12081d;

    public k0(int i) {
        super(jxl.biff.i0.d0);
        this.f12080c = i;
        byte[] bArr = new byte[2];
        this.f12081d = bArr;
        jxl.biff.d0.f(i, bArr, 0);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12081d;
    }
}
