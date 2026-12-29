package jxl.write.biff;

/* JADX INFO: compiled from: SCLRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class s1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12133c;

    public s1(int i) {
        super(jxl.biff.i0.E0);
        this.f12133c = i;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[4];
        jxl.biff.d0.f(this.f12133c, bArr, 0);
        jxl.biff.d0.f(100, bArr, 2);
        return bArr;
    }
}
