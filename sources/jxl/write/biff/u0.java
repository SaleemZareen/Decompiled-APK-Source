package jxl.write.biff;

/* JADX INFO: compiled from: MMSRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class u0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f12150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f12152e;

    public u0(int i, int i2) {
        super(jxl.biff.i0.i0);
        byte b2 = (byte) i;
        this.f12150c = b2;
        byte b3 = (byte) i2;
        this.f12151d = b3;
        this.f12152e = new byte[]{b2, b3};
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12152e;
    }
}
