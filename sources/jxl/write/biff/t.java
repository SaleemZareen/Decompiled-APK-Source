package jxl.write.biff;

/* JADX INFO: compiled from: DefaultColumnWidth.java */
/* JADX INFO: loaded from: classes2.dex */
class t extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12141d;

    public t(int i) {
        super(jxl.biff.i0.B);
        this.f12140c = i;
        byte[] bArr = new byte[2];
        this.f12141d = bArr;
        jxl.biff.d0.f(i, bArr, 0);
    }

    @Override // jxl.biff.l0
    protected byte[] y() {
        return this.f12141d;
    }
}
