package jxl.write.biff;

/* JADX INFO: compiled from: StringRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class b2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12015c;

    public b2(String str) {
        super(jxl.biff.i0.v);
        this.f12015c = str;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.f12015c.length() * 2) + 3];
        jxl.biff.d0.f(this.f12015c.length(), bArr, 0);
        bArr[2] = 1;
        jxl.biff.h0.e(this.f12015c, bArr, 3);
        return bArr;
    }
}
