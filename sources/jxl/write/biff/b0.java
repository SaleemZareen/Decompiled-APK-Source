package jxl.write.biff;

/* JADX INFO: compiled from: ExternalNameRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class b0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12012c;

    public b0(String str) {
        super(jxl.biff.i0.D0);
        jxl.common.b.a(b0.class);
        this.f12012c = str;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.f12012c.length() * 2) + 12];
        bArr[6] = (byte) this.f12012c.length();
        bArr[7] = 1;
        jxl.biff.h0.e(this.f12012c, bArr, 8);
        int length = (this.f12012c.length() * 2) + 8;
        bArr[length] = 2;
        bArr[length + 1] = 0;
        bArr[length + 2] = 28;
        bArr[length + 3] = 23;
        return bArr;
    }
}
