package jxl.write.biff;

/* JADX INFO: compiled from: HorizontalPageBreaksRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class m0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f12093c;

    public m0(int[] iArr) {
        super(jxl.biff.i0.u0);
        this.f12093c = iArr;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int[] iArr = this.f12093c;
        int i = 2;
        byte[] bArr = new byte[(iArr.length * 6) + 2];
        int i2 = 0;
        jxl.biff.d0.f(iArr.length, bArr, 0);
        while (true) {
            int[] iArr2 = this.f12093c;
            if (i2 >= iArr2.length) {
                return bArr;
            }
            jxl.biff.d0.f(iArr2[i2], bArr, i);
            jxl.biff.d0.f(255, bArr, i + 4);
            i += 6;
            i2++;
        }
    }
}
