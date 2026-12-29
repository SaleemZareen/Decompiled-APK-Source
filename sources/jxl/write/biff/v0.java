package jxl.write.biff;

/* JADX INFO: compiled from: MarginRecord.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class v0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f12160c;

    public v0(jxl.biff.i0 i0Var, double d2) {
        super(i0Var);
        this.f12160c = d2;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[8];
        jxl.biff.u.a(this.f12160c, bArr, 0);
        return bArr;
    }
}
