package jxl.write.biff;

/* JADX INFO: compiled from: DeltaRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class v extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f12159d;

    public v(double d2) {
        super(jxl.biff.i0.o0);
        this.f12159d = d2;
        this.f12158c = new byte[8];
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        jxl.biff.u.a(this.f12159d, this.f12158c, 0);
        return this.f12158c;
    }
}
