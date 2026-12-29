package jxl.write.biff;

/* JADX INFO: compiled from: TabIdRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class f2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12049c;

    public f2(int i) {
        super(jxl.biff.i0.u);
        this.f12049c = new byte[i * 2];
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            jxl.biff.d0.f(i3, this.f12049c, i2 * 2);
            i2 = i3;
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12049c;
    }
}
